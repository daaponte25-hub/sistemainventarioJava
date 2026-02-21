package Modelo;

import java.io.File;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Conectarbd {
    private Connection conn = null;
    private final String rutaRelativa = "inventario.db";

    public Conectarbd() {
        try {
            Class.forName("org.sqlite.JDBC");
        } catch (ClassNotFoundException ex) {
            throw new RuntimeException("No se pudo cargar el driver de SQLite: " + ex.getMessage());
        }
    }

    public Connection abrir() {
        try {
            File archivoBD = new File(rutaRelativa);
            if (!archivoBD.exists()) {
                System.err.println("️ No se encontró la base de datos en: " + archivoBD.getAbsolutePath());
                return null;
            }

            String url = "jdbc:sqlite:" + archivoBD.getPath();
            conn = DriverManager.getConnection(url);
            System.out.println("Conexión abierta a SQLite en: " + archivoBD.getAbsolutePath());

        } catch (SQLException e) {
            System.err.println("Error al abrir la conexión: " + e.getMessage());
            return null;
        }
        return conn;
    }

    public void cerrar() {
        try {
            if (conn != null && !conn.isClosed()) {
                conn.close();
                conn = null;
                System.out.println("Conexión cerrada.");
            }
        } catch (SQLException e) {
            System.err.println(" Error al cerrar la conexión: " + e.getMessage());
        }
    }

    public boolean ejecutarUpdate(String querySQL) {
        try {
            abrir();
            if (conn == null) return false;

            Statement stmt = conn.createStatement();
            stmt.executeUpdate(querySQL);
            return true;
        } catch (Exception ex) {
            ex.printStackTrace();
        } finally {
            cerrar();
        }
        return false;
    }

    public ResultSet ejecutarQuery(String querySQL) {
        try {
            abrir();
            if (conn == null) return null;

            Statement stmt = conn.createStatement();
            return stmt.executeQuery(querySQL);
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return null;
    }
}
