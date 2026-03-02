/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

import java.sql.Date;

/**
 *
 * @author jorge
 */
public class VentasHoy {
    // Clase para las columnas que se mostraran en la interfaz Ventas Hoy. En esta clase abran columnas de 3 diferentes tablas
    
    private int id; // id venta
    private String numeroFactura;
    private String cedula;//cedula cliente
    private String cliente;
    private String vendedor;
    private float total;
    private Date fecha;
    
    
    public VentasHoy(){
        
    }

    public VentasHoy(int id, String numeroFactura,String cedula, String cliente, String vendedor, float total, Date fecha) {
        this.id = id;
        this.numeroFactura = numeroFactura;
        this.cedula = cedula;
        this.cliente = cliente;
        this.vendedor = vendedor;
        this.total = total;
        this.fecha = fecha;
    }
    
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNumeroFactura() {
        return numeroFactura;
    }

    public void setNumeroFactura(String numeroFactura) {
        this.numeroFactura = numeroFactura;
    }

    public String getCedula() {
        return cedula;
    }

    public void setCedula(String cedula) {
        this.cedula = cedula;
    }

    public String getCliente() {
        return cliente;
    }

    public void setCliente(String cliente) {
        this.cliente = cliente;
    }

    public String getVendedor() {
        return vendedor;
    }

    public void setVendedor(String vendedor) {
        this.vendedor = vendedor;
    }

    public float getTotal() {
        return total;
    }

    public void setTotal(float total) {
        this.total = total;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }
    
    
    
}
