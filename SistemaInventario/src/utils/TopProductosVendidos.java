package utils;

import controlador.ProductoController;
import Modelo.Producto;

import java.util.*;
import java.util.stream.Collectors;

public class TopProductosVendidos extends TopProductos {
    private final ProductoController productoController;

    public TopProductosVendidos() {
        super("Top 5 Productos más Vendidos");
        this.productoController = new ProductoController();
    }

    @Override
    public void actualizar() {
        List<Producto> lista = productoController.listarProductos();

        // Filtrar solo productos con estado "Vendido"
        Map<String, Long> conteoPorProducto = lista.stream()
            .filter(p -> "Vendido".equalsIgnoreCase(p.getEstado()))
            .collect(Collectors.groupingBy(Producto::getNombre, Collectors.counting()));

        // Ordenar descendente por cantidad y tomar top 5
        productos = conteoPorProducto.entrySet().stream()
            .sorted((a, b) -> Long.compare(b.getValue(), a.getValue()))
            .limit(5)
            .map(Map.Entry::getKey)
            .collect(Collectors.toList());
    }
}
