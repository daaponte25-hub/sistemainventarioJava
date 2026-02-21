package dao;

import Modelo.Categoria;
import Modelo.Conectarbd;
import Modelo.Producto;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProductoDAO {

    // Insertar nuevo producto
    public boolean insertarProducto(Producto producto) {
        String sql = "INSERT INTO Producto (nombre, descripcion, numeroSerie, modelo, precio, estado, imagen, idCategoria) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = new Conectarbd().abrir();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, producto.getNombre());
            stmt.setString(2, producto.getDescripcion());
            stmt.setString(3, producto.getNumeroSerie());
            stmt.setString(4, producto.getModelo());
            stmt.setFloat(5, producto.getPrecio());
            stmt.setString(6, producto.getEstado());
            stmt.setString(7, producto.getImagen());
            stmt.setInt(8, producto.getCategoria().getIdCategoria());

            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("Error al insertar producto: " + e.getMessage());
            return false;
        }
    }

    public List<Producto> listarProductos() {
    List<Producto> lista = new ArrayList<>();
    String sql = "SELECT p.*, c.nombreCategoria " +
                 "FROM Producto p " +
                 "JOIN Categoria c ON p.idCategoria = c.idCategoria";

    try (Connection conn = new Conectarbd().abrir();
         Statement stmt = conn.createStatement();
         ResultSet rs = stmt.executeQuery(sql)) {

        while (rs.next()) {
            Producto p = new Producto();
            p.setIdProducto(rs.getInt("idProducto"));
            p.setNombre(rs.getString("nombre"));
            p.setDescripcion(rs.getString("descripcion"));
            p.setNumeroSerie(rs.getString("numeroSerie"));
            p.setModelo(rs.getString("modelo"));
            p.setPrecio(rs.getFloat("precio"));
            p.setEstado(rs.getString("estado"));
            p.setImagen(rs.getString("imagen"));

            Categoria c = new Categoria();
            c.setIdCategoria(rs.getInt("idCategoria"));
            c.setNombreCategoria(rs.getString("nombreCategoria")); // <-- ahora sí
            p.setCategoria(c);

            lista.add(p);
        }

    } catch (SQLException e) {
        System.err.println("Error al listar productos: " + e.getMessage());
    }

    return lista;
}


    public Producto buscarProducto(int idProducto) {
    String sql = "SELECT p.*, c.nombreCategoria " +
                 "FROM Producto p " +
                 "JOIN Categoria c ON p.idCategoria = c.idCategoria " +
                 "WHERE p.idProducto = ?";
    try (Connection conn = new Conectarbd().abrir();
         PreparedStatement stmt = conn.prepareStatement(sql)) {

        stmt.setInt(1, idProducto);
        ResultSet rs = stmt.executeQuery();

        if (rs.next()) {
            Producto p = new Producto();
            p.setIdProducto(rs.getInt("idProducto"));
            p.setNombre(rs.getString("nombre"));
            p.setDescripcion(rs.getString("descripcion"));
            p.setNumeroSerie(rs.getString("numeroSerie"));
            p.setModelo(rs.getString("modelo"));
            p.setPrecio(rs.getFloat("precio"));
            p.setEstado(rs.getString("estado"));
            p.setImagen(rs.getString("imagen"));

            Categoria c = new Categoria();
            c.setIdCategoria(rs.getInt("idCategoria"));
            c.setNombreCategoria(rs.getString("nombreCategoria")); // <-- aquí también
            p.setCategoria(c);

            return p;
        }

    } catch (SQLException e) {
        System.err.println("Error al buscar producto: " + e.getMessage());
    }

    return null;
}


    // Actualizar producto existente
    public boolean actualizarProducto(Producto producto) {
        String sql = "UPDATE Producto SET nombre = ?, descripcion = ?, numeroSerie = ?, modelo = ?, " +
                     "precio = ?, estado = ?, imagen = ?, idCategoria = ? WHERE idProducto = ?";
        try (Connection conn = new Conectarbd().abrir();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, producto.getNombre());
            stmt.setString(2, producto.getDescripcion());
            stmt.setString(3, producto.getNumeroSerie());
            stmt.setString(4, producto.getModelo());
            stmt.setFloat(5, producto.getPrecio());
            stmt.setString(6, producto.getEstado());
            stmt.setString(7, producto.getImagen());
            stmt.setInt(8, producto.getCategoria().getIdCategoria());
            stmt.setInt(9, producto.getIdProducto());

            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("Error al actualizar producto: " + e.getMessage());
            return false;
        }
    }

    // Eliminar producto por ID
    public boolean eliminarProducto(int idProducto) {
        String sql = "DELETE FROM Producto WHERE idProducto = ?";
        try (Connection conn = new Conectarbd().abrir();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, idProducto);
            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("Error al eliminar producto: " + e.getMessage());
            return false;
        }
    }
    
    public int contarProductos() throws SQLException {
    String sql = "SELECT COUNT(*) AS total FROM Producto";
    try (Connection conn = new Conectarbd().abrir();
         PreparedStatement stmt = conn.prepareStatement(sql);
         ResultSet rs = stmt.executeQuery()) {
        if (rs.next()) {
            return rs.getInt("total");
        }
    }
    return 0;
}

public int contarProductosVendidos() throws SQLException {
    String sql = "SELECT COUNT(*) AS vendidos FROM Producto WHERE estado = 'Vendido'";
    try (Connection conn = new Conectarbd().abrir();
         PreparedStatement stmt = conn.prepareStatement(sql);
         ResultSet rs = stmt.executeQuery()) {
        if (rs.next()) {
            return rs.getInt("vendidos");
        }
    }
    return 0;
}



}
