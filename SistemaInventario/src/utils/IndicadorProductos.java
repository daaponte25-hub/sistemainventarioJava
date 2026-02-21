package utils;

import controlador.ProductoController;

public class IndicadorProductos extends Indicador {
    private ProductoController productoController;

    public IndicadorProductos() {
        super("Total Productos");
        productoController = new ProductoController();
    }

    @Override
    public void actualizar() {
        valor = productoController.listarProductos().size();
    }
}
