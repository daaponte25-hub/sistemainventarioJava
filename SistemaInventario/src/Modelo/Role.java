/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author 58414
 */
public class Role {
    private int idRole;
    private String nombreRole;
    private String descripcion;

    public Role() {}

    public Role(int idRole, String nombreRole, String descripcion) {
        this.idRole = idRole;
        this.nombreRole = nombreRole;
        this.descripcion = descripcion;
    }

    public int getIdRole() {
        return idRole;
    }

    public void setIdRole(int idRole) {
        this.idRole = idRole;
    }

    public String getNombreRole() {
        return nombreRole;
    }

    public void setNombreRole(String nombreRole) {
        this.nombreRole = nombreRole;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
    
    @Override
public String toString() {
    return nombreRole;
}

}
