
package sn.isep.isepcash;

import java.sql.Connection;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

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

    String sql = "INSERT INTO compte (numero, titulaire, type, solde) VALUES ('"
            + c.getNumero() + "', '"
            + c.getTitulaire() + "', '"
            + c.getType() + "', "
            + c.getSolde() + ")";

    return executer(sql) > 0;
    }
}
