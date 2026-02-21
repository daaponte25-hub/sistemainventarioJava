package dao;

import Modelo.Conectarbd;
import Modelo.DetalleOrden;
import Modelo.Orden;
import Modelo.Producto;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DetalleOrdenDAO {
    private final Conectarbd conexion;

    public DetalleOrdenDAO() {
        this.conexion = new Conectarbd();
    }

    // Insertar un detalle de orden
    public void insertarDetalle(DetalleOrden detalle) throws SQLException {
        String sql = "INSERT INTO DetalleOrden (idOrden, idProducto, cantidad, precioUnitario) VALUES (?, ?, ?, ?)";
        Connection conn = conexion.abrir();
        if (conn == null) {
            throw new SQLException("No se pudo abrir conexión a la BD (inventario.db no encontrado).");
        }
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, detalle.getOrden().getIdOrden());
            stmt.setInt(2, detalle.getProducto().getIdProducto());
            stmt.setInt(3, detalle.getCantidad());
            stmt.setFloat(4, detalle.getPrecioUnitario());
            stmt.executeUpdate();
        }
    }

    // Listar detalles de una orden específica
    public List<DetalleOrden> listarDetallesPorOrden(int idOrden) throws SQLException {
        List<DetalleOrden> lista = new ArrayList<>();
        String sql = "SELECT idDetalle, idOrden, idProducto, cantidad, precioUnitario FROM DetalleOrden WHERE idOrden = ?";
        Connection conn = conexion.abrir();
        if (conn == null) {
            throw new SQLException("No se pudo abrir conexión a la BD (inventario.db no encontrado).");
        }
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idOrden);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    DetalleOrden detalle = new DetalleOrden();
                    detalle.setIdDetalle(rs.getInt("idDetalle"));
                    detalle.setCantidad(rs.getInt("cantidad"));
                    detalle.setPrecioUnitario(rs.getFloat("precioUnitario"));

                    Orden orden = new Orden();
                    orden.setIdOrden(rs.getInt("idOrden"));
                    detalle.setOrden(orden);

                    Producto producto = new Producto();
                    producto.setIdProducto(rs.getInt("idProducto"));
                    detalle.setProducto(producto);

                    lista.add(detalle);
                }
            }
        }
        return lista;
    }

    // Eliminar un detalle de orden
    public boolean eliminarDetalle(int idDetalle) throws SQLException {
        String sql = "DELETE FROM DetalleOrden WHERE idDetalle = ?";
        Connection conn = conexion.abrir();
        if (conn == null) {
            throw new SQLException("No se pudo abrir conexión a la BD (inventario.db no encontrado).");
        }
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idDetalle);
            return stmt.executeUpdate() > 0;
        }
    }

    // Listar todos los detalles con datos asociados de Orden y Producto (para la alerta)
    public List<DetalleOrden> listarDetallesConOrden() throws SQLException {
        List<DetalleOrden> lista = new ArrayList<>();
        String sql = "SELECT d.idDetalle, d.cantidad, d.precioUnitario, " +
                     "p.idProducto, p.nombre, " +
                     "o.idOrden, o.estado " +
                     "FROM DetalleOrden d " +
                     "JOIN Producto p ON d.idProducto = p.idProducto " +
                     "JOIN Orden o ON d.idOrden = o.idOrden";
        Connection conn = conexion.abrir();
        if (conn == null) {
            throw new SQLException("No se pudo abrir conexión a la BD (inventario.db no encontrado).");
        }
        try (PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Producto prod = new Producto();
                prod.setIdProducto(rs.getInt("idProducto"));
                prod.setNombre(rs.getString("nombre"));

                Orden orden = new Orden();
                orden.setIdOrden(rs.getInt("idOrden"));
                orden.setEstado(rs.getString("estado"));

                DetalleOrden detalle = new DetalleOrden();
                detalle.setIdDetalle(rs.getInt("idDetalle"));
                detalle.setCantidad(rs.getInt("cantidad"));
                detalle.setPrecioUnitario(rs.getFloat("precioUnitario"));
                detalle.setProducto(prod);
                detalle.setOrden(orden);

                lista.add(detalle);
            }
        }
        return lista;
    }
}
