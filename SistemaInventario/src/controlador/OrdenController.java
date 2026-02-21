package controlador;

import dao.OrdenDAO;
import Modelo.Orden;

import java.sql.SQLException;
import java.util.List;

public class OrdenController {
    private OrdenDAO ordenDAO;

    public OrdenController() {
        this.ordenDAO = new OrdenDAO();
    }

    public List<Orden> listarOrdenes() throws SQLException {
        return ordenDAO.listarOrdenes();
    }

    public Orden buscarOrden(int id) throws SQLException {
        return ordenDAO.buscarOrden(id);
    }

    public void agregarOrden(Orden orden) throws SQLException {
        ordenDAO.insertarOrden(orden);
    }

    public boolean eliminarOrden(int id) throws SQLException {
        return ordenDAO.eliminarOrden(id);
    }
}
