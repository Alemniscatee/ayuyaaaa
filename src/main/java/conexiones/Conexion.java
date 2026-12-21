package conexiones;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {

    public static Connection obtener() throws SQLException {
        String url = System.getenv().getOrDefault(
                "MYSQL_URL", "jdbc:mysql://localhost:3306/concesionario");
        String usuario = System.getenv().getOrDefault("MYSQL_USER", "root");
        String clave = System.getenv().getOrDefault("MYSQL_PASSWORD", "root");

        if (usuario == null || usuario.isBlank()) {
            throw new SQLException("Configure MYSQL_USER en el entorno.");
        }
        return DriverManager.getConnection(url, usuario, clave);
    }
}
