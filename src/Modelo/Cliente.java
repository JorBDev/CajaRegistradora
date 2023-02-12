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

    public Cliente() {
    }

    public Cliente(int id, String nombre, String cedula, float puntos) {
        this.id = id;
        this.nombre = nombre;
        this.cedula = cedula;
        this.puntos = puntos;
    }

    public Cliente(String nombre, String cedula, float puntos) {
        this.nombre = nombre;
        this.cedula = cedula;
        this.puntos = puntos;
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
    
    
    
}
