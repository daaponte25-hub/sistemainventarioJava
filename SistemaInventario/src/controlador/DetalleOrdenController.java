package controlador;

import dao.DetalleOrdenDAO;
import Modelo.DetalleOrden;

import java.sql.SQLException;
import java.util.List;

public class DetalleOrdenController {
    private DetalleOrdenDAO detalleDAO;

    public DetalleOrdenController() {
        this.detalleDAO = new DetalleOrdenDAO();
    }

    public void agregarDetalle(DetalleOrden detalle) throws SQLException {
        detalleDAO.insertarDetalle(detalle);
    }

    public List<DetalleOrden> listarDetallesPorOrden(int idOrden) throws SQLException {
        return detalleDAO.listarDetallesPorOrden(idOrden);
    }

    public boolean eliminarDetalle(int idDetalle) throws SQLException {
        return detalleDAO.eliminarDetalle(idDetalle);
    }
    
    public List<DetalleOrden> listarDetallesConOrden() throws SQLException {
    return detalleDAO.listarDetallesConOrden();
}

}
