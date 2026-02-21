package dao;

import Modelo.Conectarbd;
import Modelo.Proveedor;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProveedorDAO {
    public List<Proveedor> listar() {
        List<Proveedor> lista = new ArrayList<>();
        String sql = "SELECT idProveedor, nombreProveedor FROM Proveedor";

        try (Connection conn = new Conectarbd().abrir();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Proveedor p = new Proveedor();
                p.setIdProveedor(rs.getInt("idProveedor"));
                p.setNombreProveedor(rs.getString("nombreProveedor"));
                lista.add(p);
            }

        } catch (SQLException e) {
            System.err.println("Error al listar proveedores: " + e.getMessage());
        }

        return lista;
    }
    
    public Proveedor buscarPorNombre(String nombre) {
    String sql = "SELECT idProveedor, nombreProveedor FROM Proveedor WHERE nombreProveedor = ?";
    try (Connection conn = new Conectarbd().abrir();
         PreparedStatement stmt = conn.prepareStatement(sql)) {

        stmt.setString(1, nombre);
        ResultSet rs = stmt.executeQuery();

        if (rs.next()) {
            Proveedor p = new Proveedor();
            p.setIdProveedor(rs.getInt("idProveedor"));
            p.setNombreProveedor(rs.getString("nombreProveedor"));
            return p;
        }

    } catch (SQLException e) {
        System.err.println("Error al buscar proveedor: " + e.getMessage());
    }

    return null;
}
    
    public boolean crear(Proveedor proveedor) {
    String sql = "INSERT INTO Proveedor (nombreProveedor, contacto) VALUES (?, ?)";
    try (Connection conn = new Conectarbd().abrir();
         PreparedStatement stmt = conn.prepareStatement(sql)) {

        stmt.setString(1, proveedor.getNombreProveedor());
        stmt.setString(2, proveedor.getContacto());

        return stmt.executeUpdate() > 0;

    } catch (SQLException e) {
        System.err.println("Error al crear proveedor: " + e.getMessage());
        return false;
    }
}

public boolean eliminar(int idProveedor) {
    String sql = "DELETE FROM Proveedor WHERE idProveedor = ?";
    try (Connection conn = new Conectarbd().abrir();
         PreparedStatement stmt = conn.prepareStatement(sql)) {

        stmt.setInt(1, idProveedor);
        return stmt.executeUpdate() > 0;

    } catch (SQLException e) {
        System.err.println("Error al eliminar proveedor: " + e.getMessage());
        return false;
    }
}


    
    
    
}
