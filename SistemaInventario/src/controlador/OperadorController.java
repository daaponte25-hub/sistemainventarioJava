package controlador;

import Modelo.Operador;
import Modelo.Role;
import dao.OperadorDAO;
import java.util.List;

public class OperadorController {
    private final OperadorDAO dao;

    public OperadorController() {
        this.dao = new OperadorDAO();
    }

    public Operador login(String usuario, String clave) {
        return dao.login(usuario, clave);
    }

    public boolean crearOperador(Operador operador) {
        return dao.crear(operador);
    }

    public List<Operador> listarOperadores() {
        return dao.listar();
    }

    public boolean actualizarOperador(Operador operador) {
        return dao.actualizar(operador);
    }

    public boolean eliminarOperador(int idUsuario) {
        return dao.eliminar(idUsuario);
    }
    
    public List<Role> listarRoles() {
    return dao.listarRoles();
}

}
