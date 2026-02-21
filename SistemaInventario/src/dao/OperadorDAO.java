package dao;

import Modelo.Operador;
import Modelo.Role;
import Modelo.Conectarbd;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class OperadorDAO {

    public Operador login(String usuario, String clave) {
    Operador operador = null;
    Conectarbd conexion = new Conectarbd();

    String sql = "SELECT o.idUsuario, o.nombreUsuario, o.correo, o.clave, o.estado, " +
             "r.idRole, r.nombreRole, r.descripcion " +
             "FROM Operador o " +
             "LEFT JOIN Role r ON o.idRole = r.idRole " +
             "WHERE o.nombreUsuario = ? COLLATE NOCASE";


    try (Connection conn = conexion.abrir();
         PreparedStatement stmt = conn.prepareStatement(sql)) {

        stmt.setString(1, usuario.trim());


        ResultSet rs = stmt.executeQuery();

        if (rs.next()) {
            System.out.println("Comparando usuario: [" + usuario.trim() + "]");
            String claveBD = rs.getString("clave").trim();
            String estado = rs.getString("estado");

            if (!claveBD.equals(clave.trim())) {
                System.out.println("Clave incorrecta para el usuario: " + usuario);
                return null;
            }

            if (!"activo".equalsIgnoreCase(estado)) {
                System.out.println(" Usuario inactivo: " + usuario);
                return null;
            }

            Role role = new Role(
                rs.getInt("idRole"),
                rs.getString("nombreRole"),
                rs.getString("descripcion")
            );

            operador = new Operador(
                rs.getInt("idUsuario"),
                rs.getString("nombreUsuario"),
                rs.getString("correo"),
                claveBD,
                estado,
                role
            );

            System.out.println("Login exitoso para: " + usuario);

        } else {
            System.out.println(" Usuario no existe: " + usuario);
        }

    } catch (SQLException e) {
        System.err.println("Error en login: " + e.getMessage());
    }

    return operador;
}





    //  Crear operador
    public boolean crear(Operador operador) {
        String sql = "INSERT INTO Operador (nombreUsuario, correo, clave, estado, idRole) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = new Conectarbd().abrir();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, operador.getNombreUsuario());
            stmt.setString(2, operador.getCorreo());
            stmt.setString(3, operador.getClave());
            stmt.setString(4, operador.getEstado());
            stmt.setInt(5, operador.getRole().getIdRole());

            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("Error al crear operador: " + e.getMessage());
            return false;
        }
    }

    //  Listar operadores
    public List<Operador> listar() {
        List<Operador> lista = new ArrayList<>();
        String sql = "SELECT o.idUsuario, o.nombreUsuario, o.correo, o.clave, o.estado, " +
                     "r.idRole, r.nombreRole, r.descripcion " +
                     "FROM Operador o " +
                     "JOIN Role r ON o.idRole = r.idRole";

        try (Connection conn = new Conectarbd().abrir();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Role role = new Role(
                    rs.getInt("idRole"),
                    rs.getString("nombreRole"),
                    rs.getString("descripcion")
                );

                Operador operador = new Operador(
                    rs.getInt("idUsuario"),
                    rs.getString("nombreUsuario"),
                    rs.getString("correo"),
                    rs.getString("clave"),
                    rs.getString("estado"),
                    role
                );

                lista.add(operador);
            }

        } catch (SQLException e) {
            System.err.println("Error al listar operadores: " + e.getMessage());
        }

        return lista;
    }

    //️ Actualizar operador
    public boolean actualizar(Operador operador) {
        String sql = "UPDATE Operador SET nombreUsuario=?, correo=?, clave=?, estado=?, idRole=? WHERE idUsuario=?";
        try (Connection conn = new Conectarbd().abrir();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, operador.getNombreUsuario());
            stmt.setString(2, operador.getCorreo());
            stmt.setString(3, operador.getClave());
            stmt.setString(4, operador.getEstado());
            stmt.setInt(5, operador.getRole().getIdRole());
            stmt.setInt(6, operador.getIdUsuario());

            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("Error al actualizar operador: " + e.getMessage());
            return false;
        }
    }

    // ️ Eliminar operador
    public boolean eliminar(int idUsuario) {
        String sql = "DELETE FROM Operador WHERE idUsuario=?";
        try (Connection conn = new Conectarbd().abrir();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, idUsuario);
            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("Error al eliminar operador: " + e.getMessage());
            return false;
        }
    }
    
    
    public List<Role> listarRoles() {
    List<Role> roles = new ArrayList<>();
    String sql = "SELECT * FROM Role";

    try (Connection conn = new Conectarbd().abrir();
         Statement stmt = conn.createStatement();
         ResultSet rs = stmt.executeQuery(sql)) {

        while (rs.next()) {
            Role r = new Role(
                rs.getInt("idRole"),
                rs.getString("nombreRole"),
                rs.getString("descripcion")
            );
            roles.add(r);
        }

    } catch (SQLException e) {
        System.err.println("Error al listar roles: " + e.getMessage());
    }

    return roles;
}

}
