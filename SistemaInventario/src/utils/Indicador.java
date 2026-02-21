package utils;

public abstract class Indicador {
    protected String nombre;
    protected int valor;

    public Indicador(String nombre) {
        this.nombre = nombre;
    }

    public abstract void actualizar();

    public String getNombre() { return nombre; }
    public int getValor() { return valor; }
}
