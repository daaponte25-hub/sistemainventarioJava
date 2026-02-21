package Modelo;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Orden {
    private int idOrden;
    private LocalDateTime fecha;
    private String estado;
    private Operador operador;
    private Proveedor proveedor;
    private float total;

    private List<DetalleOrden> detalles;

    public Orden() {
        this.detalles = new ArrayList<>();
    }

    public Orden(int idOrden, LocalDateTime fecha, String estado, Operador operador,
                 Proveedor proveedor, float total) {
        this.idOrden = idOrden;
        this.fecha = fecha;
        this.estado = estado;
        this.operador = operador;
        this.proveedor = proveedor;
        this.total = total;
        this.detalles = new ArrayList<>();
    }

    // Getters y Setters
    public int getIdOrden() { return idOrden; }
    public void setIdOrden(int idOrden) { this.idOrden = idOrden; }

    public LocalDateTime getFecha() { return fecha; }
    public void setFecha(LocalDateTime fecha) { this.fecha = fecha; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public Operador getOperador() { return operador; }
    public void setOperador(Operador operador) { this.operador = operador; }

    public Proveedor getProveedor() { return proveedor; }
    public void setProveedor(Proveedor proveedor) { this.proveedor = proveedor; }

    public float getTotal() { return total; }
    public void setTotal(float total) { this.total = total; }

    public List<DetalleOrden> getDetalles() { return detalles; }
    public void setDetalles(List<DetalleOrden> detalles) { this.detalles = detalles; }

    // Método auxiliar opcional
    public float calcularTotal() {
        float suma = 0;
        for (DetalleOrden d : detalles) {
            suma += d.getSubtotal();
        }
        return suma;
    }
}
