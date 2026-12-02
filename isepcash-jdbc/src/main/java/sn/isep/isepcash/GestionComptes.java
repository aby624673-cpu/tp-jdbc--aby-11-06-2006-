
package sn.isep.isepcash;

import java.sql.Connection;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.LinkedHashMap;

public class GestionComptes {

    private ConnexionBD bd;

    public GestionComptes(ConnexionBD bd) {
        this.bd = bd;
    }

    private int executer(String sql) throws SQLException {
        try (Connection cx = bd.ouvrir();
             Statement st = cx.createStatement()) {

            return st.executeUpdate(sql);
        }
    }

    public void creerTable() throws SQLException {
        executer("DROP TABLE IF EXISTS compte");

        String sql = "CREATE TABLE compte ("
                + "numero VARCHAR(9) PRIMARY KEY, "
                + "titulaire VARCHAR(80) NOT NULL, "
                + "type CHAR(3) NOT NULL, "
                + "solde BIGINT NOT NULL DEFAULT 0"
                + ")";

        executer(sql);
    }

    public List<String> colonnes() throws SQLException {
        List<String> resultat = new ArrayList<>();

        String sql = "SHOW COLUMNS FROM compte";

        try (Connection cx = bd.ouvrir();
             Statement st = cx.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                String colonne = rs.getString("Field")
                        + " " + rs.getString("Type");

                resultat.add(colonne);
            }
        }

        return resultat;
    }

   public boolean ajouter(Compte c) throws SQLException {

    // Vérifier si le numéro existe déjà
    if (trouver(c.getNumero()) != null) {
        return false;
    }

    String sql = "INSERT INTO compte (numero, titulaire, type, solde) VALUES ('"
            + c.getNumero() + "', '"
            + c.getTitulaire() + "', '"
            + c.getType() + "', "
            + c.getSolde() + ")";

    return executer(sql) > 0;
    }

// PARTIE 6 : UPDATE

// 1. Déposer de l'argent sur un compte
public int deposer(String numero, long montant) throws SQLException {

    String sql = "UPDATE compte SET solde = solde + "
            + montant
            + " WHERE numero = '" + numero + "'";

    return executer(sql);
}

// 2. Changer le titulaire d'un compte
    public int changerTitulaire(String numero, String titulaire)
            throws SQLException {

        String sql = "UPDATE compte SET titulaire = '"
            + titulaire
            + "' WHERE numero = '" + numero + "'";

        return executer(sql);
    }

    // 3. Ajouter un bonus à tous les comptes d'un type
    public int bonusParType(String type, long bonus) throws SQLException {

        String sql = "UPDATE compte SET solde = solde + "
                + bonus
                + " WHERE type = '" + type + "'";

            return executer(sql);
        }
        // PARTIE 7 : DELETE

    // Supprimer un compte à partir de son numéro
    public int supprimer(String numero) throws SQLException {

        String sql = "DELETE FROM compte WHERE numero = '"
                + numero + "'";

        return executer(sql);
    }

    //  Supprimer tous les comptes dont le solde est nul
    public int supprimerSoldesNuls() throws SQLException {

        String sql = "DELETE FROM compte WHERE solde = 0";

        return executer(sql);
    }


    // PARTIE 5 : SELECT

    private List<Compte> selectionner(String sql) throws SQLException {

        List<Compte> comptes = new ArrayList<>();

        try (Connection cx = bd.ouvrir();
             Statement st = cx.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {

                Compte c = new Compte(
                        rs.getString("numero"),
                        rs.getString("titulaire"),
                        rs.getString("type"),
                        rs.getLong("solde")
                );

                comptes.add(c);
            }
        }

        return comptes;
    }

    // Lister tous les comptes
    public List<Compte> lister() throws SQLException {
        return selectionner(
                "SELECT * FROM compte ORDER BY numero"
        );
    }

    //  Trouver un compte par son numéro
    public Compte trouver(String numero) throws SQLException {

        String sql = "SELECT * FROM compte WHERE numero = '" + numero + "'";

        List<Compte> comptes = selectionner(sql);

        if (comptes.isEmpty()) {
            return null;
        }

        return comptes.get(0);
    }

    //  Lister les comptes par type
    public List<Compte> listerParType(String type) throws SQLException {

        String sql = "SELECT * FROM compte WHERE type = '"
                + type + "' ORDER BY solde DESC";

        return selectionner(sql);
    }

    //  Lister les comptes ayant un solde au moins égal au seuil
    public List<Compte> soldeAuMoins(long seuil) throws SQLException {

        String sql = "SELECT * FROM compte WHERE solde >= "
                + seuil + " ORDER BY numero";

        return selectionner(sql);
    }

    //  Statistiques par type
    public Map<String, long[]> statistiquesParType() throws SQLException {

        Map<String, long[]> statistiques = new LinkedHashMap<>();

        String sql = "SELECT type, COUNT(*) AS nombre, "
                + "SUM(solde) AS total "
                + "FROM compte GROUP BY type ORDER BY type";

        try (Connection cx = bd.ouvrir();
             Statement st = cx.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {

                String type = rs.getString("type");
                long nombre = rs.getLong("nombre");
                long total = rs.getLong("total");

                statistiques.put(type, new long[]{nombre, total});
            }
        }

        return statistiques;
    }
    // PARTIE 8 : ALTER TABLE

    //  Ajouter une colonne
    public void ajouterColonne(String definition) throws SQLException {
        String sql = "ALTER TABLE compte ADD COLUMN " + definition;
        executer(sql);
    }
    // 2. Modifier une colonne
    public void modifierColonne(String definition) throws SQLException {
        String sql = "ALTER TABLE compte MODIFY COLUMN " + definition;
        executer(sql);
    }
        // 3. Renommer une colonne
    public void renommerColonne(String ancien, String nouveau)
            throws SQLException {
        String sql = "ALTER TABLE compte RENAME COLUMN "
                + ancien + " TO " + nouveau;
        executer(sql);
    }
    // 4. Supprimer une colonne
    public void supprimerColonne(String nom) throws SQLException {
        String sql = "ALTER TABLE compte DROP COLUMN " + nom;
        executer(sql);
    }
}
