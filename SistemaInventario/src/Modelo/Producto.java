package Modelo;

public class Producto {
    private int idProducto;
    private String nombre;
    private String descripcion;
    private String numeroSerie;
    private String modelo;
    private float precio;
    private String estado;
    private String imagen;

    private Categoria categoria; 

    public Producto() {}

    public Producto(int idProducto, String nombre, String descripcion, String numeroSerie,
                    String modelo, float precio, String estado, String imagen,
                    Categoria categoria) {
        this.idProducto = idProducto;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.numeroSerie = numeroSerie;
        this.modelo = modelo;
        this.precio = precio;
        this.estado = estado;
        this.imagen = imagen;
        this.categoria = categoria;
    }

    public int getIdProducto() { return idProducto; }
    public void setIdProducto(int idProducto) { this.idProducto = idProducto; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public String getNumeroSerie() { return numeroSerie; }
    public void setNumeroSerie(String numeroSerie) { this.numeroSerie = numeroSerie; }

    public String getModelo() { return modelo; }
    public void setModelo(String modelo) { this.modelo = modelo; }

    public float getPrecio() { return precio; }
    public void setPrecio(float precio) { this.precio = precio; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public String getImagen() { return imagen; }
    public void setImagen(String imagen) { this.imagen = imagen; }

    public Categoria getCategoria() { return categoria; }
    public void setCategoria(Categoria categoria) { this.categoria = categoria; }
}
