package controlador;

import dao.MovimientoDAO;
import dao.CategoriaDAO;
import Modelo.Categoria;
import Modelo.Conectarbd;



import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;

public class CategoriaController {
    private final CategoriaDAO dao;
    private final MovimientoDAO dao1;

    public CategoriaController() {
        this.dao = new CategoriaDAO();
        Connection conn = new Conectarbd().abrir();
        this.dao1 = new MovimientoDAO(conn);
        
    }

    // Listar todas las categorías
    public List<Categoria> listarCategorias() {
        return dao.listarCategorias();
    }

    public boolean agregarCategoria(Categoria categoria) throws SQLException {        
        try {
            dao1.registrarMovimiento("Operador","Registro Categoria" );
            return dao.insertarCategoria(categoria);
            } catch (SQLException e) {
                    throw new SQLException("No se pudo abrir conexión a la BD (inventario.db no encontrado).");
        }
        
    }
    
      

    // Actualizar categoría existente
    public boolean actualizarCategoria(Categoria categoria, String usuario) throws SQLException {
        try {
            dao1.registrarMovimiento("Operador","Actualizo Categoria" );
            return dao.actualizarCategoria(categoria);
            } catch (SQLException e) {
                    throw new SQLException("No se pudo abrir conexión a la BD (inventario.db no encontrado).");
        }
            
        
    }

    // Eliminar categoría por ID
    public boolean eliminarCategoria(int idCategoria, String usuario) {
        return dao.eliminarCategoria(idCategoria);
    }

    // Buscar categoría por ID
    public Categoria buscarCategoria(int idCategoria) {
        return dao.buscarCategoria(idCategoria);
    }
}
