package controlador;

import Modelo.Proveedor;
import dao.ProveedorDAO;
import java.sql.SQLException;
import java.util.List;

public class ProveedorController {
    private ProveedorDAO proveedorDAO;

    public ProveedorController() {
        this.proveedorDAO = new ProveedorDAO();
    }

    // Listar proveedores desde la BD
    public List<Proveedor> listarProveedores() throws SQLException {
        return proveedorDAO.listar();
    }

    // Buscar proveedor por nombre
    public Proveedor buscarPorNombre(String nombre) throws SQLException {
        return proveedorDAO.buscarPorNombre(nombre);
    }

    // Crear proveedor en la BD
    public boolean agregarProveedor(Proveedor proveedor) throws SQLException {
        return proveedorDAO.crear(proveedor);
    }

    // Eliminar proveedor en la BD
    public boolean eliminarProveedor(int id) throws SQLException {
        return proveedorDAO.eliminar(id);
    }
}
