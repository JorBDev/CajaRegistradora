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
    private String barrio;
    private String correo;

    public Cliente() {
    }

    public Cliente(String nombre, String cedula, float puntos, String telefono, String ciudad, String barrio, String correo) {
        this.nombre = nombre;
        this.cedula = cedula;
        this.puntos = puntos;
        this.telefono = telefono;
        this.ciudad = ciudad;
        this.barrio = barrio;
    }

    public Cliente(int id, String nombre, String cedula, float puntos, String telefono, String ciudad, String barrio, String correo) {
        this.id = id;
        this.nombre = nombre;
        this.cedula = cedula;
        this.puntos = puntos;
        this.telefono = telefono;
        this.ciudad = ciudad;
        this.barrio = barrio;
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

    public String getbarrio() {
        return barrio;
    }

    public void setbarrio(String barrio) {
        this.barrio = barrio;
    }

    public String getBarrio() {
        return barrio;
    }

    public void setBarrio(String barrio) {
        this.barrio = barrio;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }
    
    
}
