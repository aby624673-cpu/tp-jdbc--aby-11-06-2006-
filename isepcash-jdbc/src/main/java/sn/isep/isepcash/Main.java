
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
            0
        );

System.out.println("Insertion du doublon : "
        + gestion.ajouter(doublon));
    }
}