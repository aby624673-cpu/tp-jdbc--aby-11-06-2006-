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

        gestion.creerTable();

       
        for (String colonne : gestion.colonnes()) {
            System.out.println(colonne);
        }
    }
}