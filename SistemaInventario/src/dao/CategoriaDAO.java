package dao;

import Modelo.Categoria;
import Modelo.Conectarbd;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CategoriaDAO {

    // Listar todas las categorías
    public List<Categoria> listarCategorias() {
        List<Categoria> lista = new ArrayList<>();
        String sql = "SELECT idCategoria, nombreCategoria, descripcion FROM Categoria";

        try (Connection conn = new Conectarbd().abrir();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Categoria c = new Categoria();
                c.setIdCategoria(rs.getInt("idCategoria"));
                c.setNombreCategoria(rs.getString("nombreCategoria"));
                c.setDescripcion(rs.getString("descripcion"));
                lista.add(c);
            }

        } catch (SQLException e) {
            System.err.println("Error al listar categorías: " + e.getMessage());
        }

        return lista;
    }

    // Insertar nueva categoría
    public boolean insertarCategoria(Categoria categoria) {
        String sql = "INSERT INTO Categoria (nombreCategoria, descripcion) VALUES (?, ?)";
        try (Connection conn = new Conectarbd().abrir();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, categoria.getNombreCategoria());
            stmt.setString(2, categoria.getDescripcion());

            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("Error al insertar categoría: " + e.getMessage());
            return false;
        }
    }

    // Actualizar categoría existente
    public boolean actualizarCategoria(Categoria categoria) {
        String sql = "UPDATE Categoria SET nombreCategoria = ?, descripcion = ? WHERE idCategoria = ?";
        try (Connection conn = new Conectarbd().abrir();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, categoria.getNombreCategoria());
            stmt.setString(2, categoria.getDescripcion());
            stmt.setInt(3, categoria.getIdCategoria());

            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("Error al actualizar categoría: " + e.getMessage());
            return false;
        }
    }

    // Eliminar categoría por ID
    public boolean eliminarCategoria(int idCategoria) {
        String sql = "DELETE FROM Categoria WHERE idCategoria = ?";
        try (Connection conn = new Conectarbd().abrir();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, idCategoria);
            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("Error al eliminar categoría: " + e.getMessage());
            return false;
        }
    }

    // Buscar categoría por ID
    public Categoria buscarCategoria(int idCategoria) {
        String sql = "SELECT idCategoria, nombreCategoria, descripcion FROM Categoria WHERE idCategoria = ?";
        try (Connection conn = new Conectarbd().abrir();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, idCategoria);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return new Categoria(
                    rs.getInt("idCategoria"),
                    rs.getString("nombreCategoria"),
                    rs.getString("descripcion")
                );
            }

        } catch (SQLException e) {
            System.err.println("Error al buscar categoría: " + e.getMessage());
        }
        return null;
    }
}
