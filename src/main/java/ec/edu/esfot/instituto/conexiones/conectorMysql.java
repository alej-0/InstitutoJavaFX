package ec.edu.esfot.instituto.conexiones;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class conectorMysql {
    private static final String URL =
            "jdbc:mysql://localhost:3306/instituto?useSSL=false&serverTimezone=UTC&connectTimeout=5000";
    private static final String USER = "root";
    private static final String PASS = "";

    public static Connection conectar() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }
}