package sn.isep.isepcash;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.SQLException;

public class Main {

    public static void main(String[] args)
            throws IOException, SQLException {

        ConnexionBD bd = ConnexionBD.depuisFichier("db.properties");

        //partie 2 pour tester la connexion et vérifier la version de la base de données
        try (Connection cx = bd.ouvrir()) {
            DatabaseMetaData meta = cx.getMetaData();

            System.out.println("Connecte a "
                    + meta.getDatabaseProductName() + " "
                    + meta.getDatabaseProductVersion());
        }

        // Partie 3 : création de la table
        GestionComptes gestion = new GestionComptes(bd);

        //gestion.creerTable(); table deja creer

       
        for (String colonne : gestion.colonnes()) {
            System.out.println(colonne);
        }
        // Partie 4 : insertion des comptes

        Compte compte1 = new Compte("771234567", "Awa Diop", "STD", 200000);
        Compte compte2 = new Compte("781112233", "Moussa Fall", "PRM", 300000);
        Compte compte3 = new Compte("701234500", "Fatou Sarr", "MAR", 15000);
        Compte compte4 = new Compte("761010101", "Ibrahima Ndiaye", "STD", 0);
        Compte compte5 = new Compte("751112222", "Khady Ba", "PRM", 0);
        Compte compte6 = new Compte("771234567", "Doublon", "STD", 0);

        System.out.println(gestion.ajouter(compte1));
        System.out.println(gestion.ajouter(compte2));
        System.out.println(gestion.ajouter(compte3));
        System.out.println(gestion.ajouter(compte4));
        System.out.println(gestion.ajouter(compte5));
        System.out.println(gestion.ajouter(compte6));
        Compte compte7 = new Compte("791234567", "Ndeye N'Diaye", "STD", 50000);
        System.out.println(gestion.ajouter(compte7));
        }
}