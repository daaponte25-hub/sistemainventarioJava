package utils;

import controlador.ProductoController;
import Modelo.Producto;

public class IndicadorEnStock extends Indicador {
    private final ProductoController productoController;

    public IndicadorEnStock() {
        super("Productos en Stock");
        this.productoController = new ProductoController();
    }

    @Override
    public void actualizar() {
        // Cuenta los productos con estado "Disponible"
        valor = (int) productoController.listarProductos()
            .stream()
            .filter(p -> "Disponible".equalsIgnoreCase(p.getEstado()))
            .count();
    }
}
