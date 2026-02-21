package controlador;

import Modelo.Conectarbd;
import Modelo.Producto;
import dao.MovimientoDAO;
import dao.ProductoDAO;
import java.sql.Connection;
import java.util.List;
import java.sql.SQLException;



/**
 * Controlador para gestionar las operaciones de Producto,
 * delegando las acciones al DAO correspondiente.
 */
public class ProductoController {
    private final ProductoDAO dao;
    private final MovimientoDAO dao1;

    public ProductoController() {
        this.dao = new ProductoDAO();
        Connection conn = new Conectarbd().abrir();
        this.dao1 = new MovimientoDAO(conn);
    }

    // Listar todos los productos
    public List<Producto> listarProductos() {
        return dao.listarProductos();
    }

    // Agregar nuevo producto
    public boolean agregarProducto(Producto producto) throws SQLException {
        try {
            dao1.registrarMovimiento("Operador","Agrego Nuevo Producto" );
            return dao.insertarProducto(producto);
            } catch (SQLException e) {
                    throw new SQLException("No se pudo abrir conexión a la BD (inventario.db no encontrado).");
        }
        
        
    }

    // Actualizar producto existente
    public boolean actualizarProducto(Producto producto) throws SQLException{
        try {
            dao1.registrarMovimiento("Operador","Actualizo Producto" );
            return dao.actualizarProducto(producto);
            } catch (SQLException e) {
                    throw new SQLException("No se pudo abrir conexión a la BD (inventario.db no encontrado).");
        }
        
    }

    // Eliminar producto por ID
    public boolean eliminarProducto(int idProducto) {
        return dao.eliminarProducto(idProducto);
    }

    // Buscar producto por ID
    public Producto buscarProducto(int idProducto) {
        return dao.buscarProducto(idProducto);
    }
    
    public List<Producto> listarProductosDisponibles() {
    return dao.listarProductos()
              .stream()
              .filter(p -> "Disponible".equalsIgnoreCase(p.getEstado()))
              .toList();
}
    

public int contarProductos() throws SQLException {
    return dao.contarProductos();
}

public int contarProductosVendidos() throws SQLException {
    return dao.contarProductosVendidos();
}


    

}
