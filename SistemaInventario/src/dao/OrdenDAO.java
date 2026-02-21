package dao;

import Modelo.Conectarbd;
import Modelo.Orden;
import Modelo.Operador;
import Modelo.Proveedor;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class OrdenDAO {
    private Conectarbd conexion;

    public OrdenDAO() {
        this.conexion = new Conectarbd();
    }

    // Insertar una nueva orden
    public void insertarOrden(Orden orden) throws SQLException {
        String sql = "INSERT INTO Orden (fecha, estado, idOperador, idProveedor, total) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = conexion.abrir();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, orden.getFecha().toString()); // LocalDateTime -> String
            stmt.setString(2, orden.getEstado());
            stmt.setInt(3, orden.getOperador().getIdUsuario());
            stmt.setInt(4, orden.getProveedor().getIdProveedor());
            stmt.setFloat(5, orden.getTotal());
            stmt.setFloat(5, orden.getTotal());
            stmt.executeUpdate();
        }
    }

    // Listar todas las órdenes
    public List<Orden> listarOrdenes() throws SQLException {
        List<Orden> lista = new ArrayList<>();
        String sql = "SELECT * FROM Orden";

        try (Connection conn = conexion.abrir();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Orden orden = new Orden();
                orden.setIdOrden(rs.getInt("idOrden"));
                orden.setFecha(LocalDateTime.parse(rs.getString("fecha")));
                orden.setEstado(rs.getString("estado"));
                orden.setTotal(rs.getFloat("total"));

                // Aquí deberías recuperar Operador y Proveedor con sus respectivos DAOs
                lista.add(orden);
            }
        }
        return lista;
    }

    // Buscar una orden por ID
    public Orden buscarOrden(int id) throws SQLException {
        String sql = "SELECT * FROM Orden WHERE idOrden = ?";
        try (Connection conn = conexion.abrir();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                Orden orden = new Orden();
                orden.setIdOrden(rs.getInt("idOrden"));
                orden.setFecha(LocalDateTime.parse(rs.getString("fecha")));
                orden.setEstado(rs.getString("estado"));
                orden.setTotal(rs.getFloat("total"));
                return orden;
            }
        }
        return null;
    }

    // Eliminar una orden
    public boolean eliminarOrden(int id) throws SQLException {
        String sql = "DELETE FROM Orden WHERE idOrden = ?";
        try (Connection conn = conexion.abrir();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;
        }
    }
}
