package controlador;

import Modelo.Movimiento;
import dao.MovimientoDAO;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

public class MovimientoController {
    private MovimientoDAO dao;

    public MovimientoController(Connection conn) {
        this.dao = new MovimientoDAO(conn);
    }

    public void registrar(String usuario, String accion) {
        try {
            dao.registrarMovimiento(usuario, accion);
        } catch (SQLException e) {
            System.err.println("Error registrando movimiento: " + e.getMessage());
        }
    }

    public List<Movimiento> listarUltimos() {
        try {
            return dao.listarUltimosMovimientos();
        } catch (SQLException e) {
            System.err.println("Error listando movimientos: " + e.getMessage());
            return List.of();
        }
    }
}
