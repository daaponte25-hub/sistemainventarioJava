package utils;

import controlador.OrdenController;
import java.sql.SQLException;

public class IndicadorOrdenes extends Indicador {
    private final OrdenController ordenController;

    public IndicadorOrdenes() {
        super("Total Órdenes");
        this.ordenController = new OrdenController();
    }

    @Override
    public void actualizar() {
        try {
            valor = ordenController.listarOrdenes().size();
        } catch (SQLException e) {
            System.err.println("Error al listar órdenes: " + e.getMessage());
            valor = 0; 
        }
    }
}
