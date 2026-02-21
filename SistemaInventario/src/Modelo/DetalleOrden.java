/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;


public class DetalleOrden {
    private int idDetalle;        // PK en la tabla DetalleOrden
    private Orden orden;          // FK -> idOrden
    private Producto producto;    // FK -> idProducto
    private int cantidad;         // NOT NULL
    private float precioUnitario; // NOT NULL

    public DetalleOrden() {}

    public DetalleOrden(int idDetalle, Orden orden, Producto producto, int cantidad, float precioUnitario) {
        this.idDetalle = idDetalle;
        this.orden = orden;
        this.producto = producto;
        this.cantidad = cantidad;
        this.precioUnitario = precioUnitario;
    }

    // Getters y Setters
    public int getIdDetalle() { return idDetalle; }
    public void setIdDetalle(int idDetalle) { this.idDetalle = idDetalle; }

    public Orden getOrden() { return orden; }
    public void setOrden(Orden orden) { this.orden = orden; }

    public Producto getProducto() { return producto; }
    public void setProducto(Producto producto) { this.producto = producto; }

    public int getCantidad() { return cantidad; }
    public void setCantidad(int cantidad) { this.cantidad = cantidad; }

    public float getPrecioUnitario() { return precioUnitario; }
    public void setPrecioUnitario(float precioUnitario) { this.precioUnitario = precioUnitario; }

    // Métodos 
    public float getSubtotal() {
        return cantidad * precioUnitario;
    }
}

