package sn.isep.isepcash;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.SQLException;

public class Main {

    public static void main(String[] args)
            throws IOException, SQLException {

        ConnexionBD bd = ConnexionBD.depuisFichier("db.properties");

        // Partie 2 : tester la connexion
        try (Connection cx = bd.ouvrir()) {
            DatabaseMetaData meta = cx.getMetaData();

            System.out.println("Connecte a "
                    + meta.getDatabaseProductName() + " "
                    + meta.getDatabaseProductVersion());
        }

        GestionComptes gestion = new GestionComptes(bd);

        /*
         * PARTIE 6 : UPDATE
         * Désactivée temporairement pour ne pas modifier
         * une nouvelle fois les soldes.
         */

        /*
         * System.out.println("\n--- Partie 6 : UPDATE ---");
         * 
         * System.out.println("Depot sur 761010101 : "
         * + gestion.deposer("761010101", 50000)
         * + " ligne(s)");
         * 
         * System.out.println("Depot sur 700000000 : "
         * + gestion.deposer("700000000", 50000)
         * + " ligne(s)");
         * 
         * System.out.println("Nouveau titulaire : "
         * + gestion.changerTitulaire(
         * "701234500",
         * "Fatou Sarr Diallo")
         * + " ligne(s)");
         * 
         * System.out.println("Bonus PRM : "
         * + gestion.bonusParType("PRM", 1000)
         * + " ligne(s)");
         * 
         * System.out.println("\nComptes après UPDATE :");
         * 
         * for (Compte c : gestion.lister()) {
         * System.out.println(c);
         * }
         */

        // Partie 3 : afficher les colonnes
        for (String colonne : gestion.colonnes()) {
            System.out.println(colonne);
        }

        // Partie 5 : afficher tous les comptes
        System.out.println("\nTous les comptes :");

        for (Compte c : gestion.lister()) {
            System.out.println(c);
        }

        // Rechercher un compte existant
        System.out.println("\nRecherche 781112233 :");
        System.out.println(gestion.trouver("781112233"));

        // Rechercher un compte inexistant
        System.out.println("\nRecherche 700000000 :");
        System.out.println(gestion.trouver("700000000"));

        // Afficher les comptes STD
        System.out.println("\nComptes STD :");

        for (Compte c : gestion.listerParType("STD")) {
            System.out.println(c);
        }

        // Afficher les comptes ayant un solde >= 100000
        System.out.println("\nSolde >= 100000 :");

        for (Compte c : gestion.soldeAuMoins(100000)) {
            System.out.println(c);
        }

        // Statistiques par type
        System.out.println("\nStatistiques par type :");

        gestion.statistiquesParType().forEach((type, valeurs) -> {
            System.out.println(type + " : "
                    + valeurs[0] + " compte(s), "
                    + valeurs[1] + " FCFA");
        });

        // Test de la gestion des doublons
        Compte doublon = new Compte(
                "771234567",
                "Doublon",
                "STD",
                0);

        System.out.println("Insertion du doublon : "
                + gestion.ajouter(doublon));

        // PARTIE 7 : DELETE

        /*
         * System.out.println("\n--- Partie 7 : DELETE ---");
         * 
         * // 1. Supprimer le compte 751112222
         * System.out.println("Suppression 751112222 : "
         * + gestion.supprimer("751112222")
         * + " ligne(s)");
         * 
         * // 2. Essayer de supprimer une deuxième fois
         * System.out.println("Suppression 751112222 : "
         * + gestion.supprimer("751112222")
         * + " ligne(s)");
         * 
         * // 3. Retirer 15 000 FCFA du compte MAR
         * gestion.deposer("701234500", -15000);
         * 
         * // 4. Supprimer les comptes dont le solde est nul
         * System.out.println("Soldes nuls supprimes : "
         * + gestion.supprimerSoldesNuls());
         * 
         * // 5. Afficher les comptes restants
         * System.out.println("\nComptes restants :");
         * 
         * for (Compte c : gestion.lister()) {
         * System.out.println(c);
         * }
         */
        // PARTIE 8 : ALTER TABLE

        System.out.println("\n--- Partie 8 : ALTER TABLE ---");

        // 1. Ajouter la colonne email
        gestion.ajouterColonne("email VARCHAR(100)");
        System.out.println("Colonne email ajoutee.");

        // 2. Ajouter la colonne ville
        gestion.ajouterColonne(
                "ville VARCHAR(40) NOT NULL DEFAULT 'Dakar'");
        System.out.println("Colonne ville ajoutee.");

        // 3. Agrandir la colonne titulaire
        gestion.modifierColonne(
                "titulaire VARCHAR(120) NOT NULL");
        System.out.println("Colonne titulaire modifiee.");
        // 4. Renommer email en courriel
        gestion.renommerColonne("email", "courriel");

        System.out.println("Colonne email renommee en courriel.");
        // 5. Afficher les colonnes
        System.out.println("\nColonnes après modification :");

        for (String colonne : gestion.colonnes()) {
            System.out.println(colonne);
        }
        // 6. Mettre à jour le courriel et la ville d'Awa
        String sql = "UPDATE compte SET courriel = 'awa.diop@isep.sn', "
                + "ville = 'Thies' WHERE numero = '771234567'";

        try (Connection cx = bd.ouvrir();
                java.sql.Statement stmt = cx.createStatement()) {

            stmt.executeUpdate(sql);
        }

        System.out.println("\nInformations des comptes :");

        try (Connection cx = bd.ouvrir();
                java.sql.Statement stmt = cx.createStatement();
                java.sql.ResultSet rs = stmt.executeQuery(
                        "SELECT numero, titulaire, ville, courriel FROM compte")) {

            while (rs.next()) {
                System.out.println(
                        rs.getString("numero") + " "
                                + rs.getString("titulaire") + " "
                                + rs.getString("ville") + " "
                                + rs.getString("courriel"));
            }
        }
        // Supprimer la colonne courriel
        gestion.supprimerColonne("courriel");

        System.out.println("\nApres DROP COLUMN :");

        // Afficher les colonnes restantes
        for (String colonne : gestion.colonnes()) {
            System.out.println(colonne);
        }

        // Afficher les comptes restants
        System.out.println("\nComptes après DROP COLUMN :");

        for (Compte c : gestion.lister()) {
            System.out.println(c);
        }
    }
}
