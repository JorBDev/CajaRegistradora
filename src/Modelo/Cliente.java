/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author jorge
 */
public class Cliente {
    private int id;
    private String nombre;
    private String cedula;
    private float puntos;
    private String telefono;
    private String ciudad;
    private String direccion;

    public Cliente() {
    }

    public Cliente(String nombre, String cedula, float puntos, String telefono, String ciudad, String direccion) {
        this.nombre = nombre;
        this.cedula = cedula;
        this.puntos = puntos;
        this.telefono = telefono;
        this.ciudad = ciudad;
        this.direccion = direccion;
    }

    public Cliente(int id, String nombre, String cedula, float puntos, String telefono, String ciudad, String direccion) {
        this.id = id;
        this.nombre = nombre;
        this.cedula = cedula;
        this.puntos = puntos;
        this.telefono = telefono;
        this.ciudad = ciudad;
        this.direccion = direccion;
    }
    
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCedula() {
        return cedula;
    }

    public void setCedula(String cedula) {
        this.cedula = cedula;
    }

    public float getPuntos() {
        return puntos;
    }

    public void setPuntos(float puntos) {
        this.puntos = puntos;
    }
    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getCiudad() {
        return ciudad;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }
    
}
