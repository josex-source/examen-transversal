package Conexion;

import Model.TallerException;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionDB {
    private static final String URL =
            "";

    private static final String USUARIO = "ADMIN";
    private static final String CONTRASENA = "";

    private ConexionDB() {
    }

    public static Connection obtenerConexion() throws TallerException {
        try {
            DriverManager.setLoginTimeout(10);
            return DriverManager.getConnection(URL, USUARIO, CONTRASENA);
        } catch (SQLException e) {
            throw new TallerException("No se pudo conectar a la base de datos Oracle: " + e.getMessage());
        }
    }
}