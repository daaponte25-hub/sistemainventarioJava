package utils;

import java.util.List;

public abstract class TopProductos {
    protected String titulo;
    protected List<String> productos;

    public TopProductos(String titulo) {
        this.titulo = titulo;
    }

    public abstract void actualizar();

    public String getTitulo() {
        return titulo;
    }

    public List<String> getProductos() {
        return productos;
    }
}
