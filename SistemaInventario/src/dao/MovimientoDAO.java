package dao;

import Modelo.Movimiento;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MovimientoDAO {
    private Connection conn;

    public MovimientoDAO(Connection conn) {
        this.conn = conn;
    }

    public void registrarMovimiento(String usuario, String accion) throws SQLException {
        String sql = "INSERT INTO movimientos (usuario, accion) VALUES (?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, usuario);
            ps.setString(2, accion);
            ps.executeUpdate();
        }
    }

    public List<Movimiento> listarUltimosMovimientos() throws SQLException {
        List<Movimiento> lista = new ArrayList<>();
        String sql = "SELECT * FROM movimientos ORDER BY fecha DESC LIMIT 50";
        try (Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Movimiento m = new Movimiento();
                m.setIdMovimiento(rs.getInt("idMovimiento"));
                m.setUsuario(rs.getString("usuario"));
                m.setAccion(rs.getString("accion"));
                m.setFecha(rs.getTimestamp("fecha"));
                lista.add(m);
            }
        }
        return lista;
    }
}
