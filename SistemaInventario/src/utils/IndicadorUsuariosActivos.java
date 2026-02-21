package utils;

import controlador.OperadorController;

public class IndicadorUsuariosActivos extends Indicador {
    private OperadorController operadorController;

    public IndicadorUsuariosActivos() {
        super("Usuarios Activos");
        operadorController = new OperadorController();
    }

    @Override
    public void actualizar() {
        valor = (int) operadorController.listarOperadores()
            .stream()
            .filter(op -> "Activo".equalsIgnoreCase(op.getEstado()))
            .count();
    }
}
