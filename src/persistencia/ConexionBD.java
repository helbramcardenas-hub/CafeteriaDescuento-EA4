package persistencia;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class ConexionBD {

    private static final String URL = "jdbc:sqlite:cafeteria.db";

    public static String probarConexion() {
        try (Connection conexion = DriverManager.getConnection(URL);
             Statement sentencia = conexion.createStatement();
             ResultSet resultado = sentencia.executeQuery("SELECT 1")) {

            if (resultado.next()) {
                return "Conexión exitosa a SQLite (consulta de prueba correcta).";
            }
            return "Conexión establecida, pero la consulta de prueba no devolvió datos.";

        } catch (SQLException e) {
            return "Error de conexión: " + e.getMessage();
        }
    }
}
