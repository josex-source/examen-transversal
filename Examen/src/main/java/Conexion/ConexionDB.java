package Conexion;

import Model.TallerException;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionDB {
    // Ejemplo con Service Name (habitual en Oracle XE / PDB):
    private static final String URL = "jdbc:oracle:thin:@//localhost:1521/XEPDB1";
    // Si usas SID en vez de Service Name, sería algo como:
    // private static final String URL = "jdbc:oracle:thin:@localhost:1521:XE";

    private static final String USUARIO = "ADMIN";
    private static final String CONTRASENA = "";

    private ConexionDB() {
    }

    public static Connection obtenerConexion() throws TallerException {
        try {
            return DriverManager.getConnection(URL, USUARIO, CONTRASENA);
        } catch (SQLException e) {
            throw new TallerException("No se pudo conectar a la base de datos Oracle: " + e.getMessage());
        }
    }
}