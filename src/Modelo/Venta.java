package Modelo;

import java.sql.Date;

/**
 *
 * @author jorge
 */
public class Venta {
    private int id;
    private int id_cliente;
    private int id_vendedor;
    private float total;
    private Date fecha;
    private int numero;
    private float impuestos;
    

    public Venta() {
    }

    public Venta(int id_cliente, int id_vendedor, float total, Date fecha, int numero, float impuestos) {
        this.id_cliente = id_cliente;
        this.id_vendedor = id_vendedor;
        this.total = total;
        this.fecha = fecha;
        this.numero = numero;
        this.impuestos = impuestos;
    }

    public Venta(int id, int id_cliente, int id_vendedor, float total, Date fecha, int numero, float impuestos) {
        this.id = id;
        this.id_cliente = id_cliente;
        this.id_vendedor = id_vendedor;
        this.total = total;
        this.fecha = fecha;
        this.numero = numero;
        this.impuestos = impuestos;
    }

    public int getId() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }


    public int getId_cliente() {
        return id_cliente;
    }

    public void setId_cliente(int id_cliente) {
        this.id_cliente = id_cliente;
    }

    public int getId_vendedor() {
        return id_vendedor;
    }

    public void setId_vendedor(int id_vendedor) {
        this.id_vendedor = id_vendedor;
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
    
    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public float getImpuestos() {
        return impuestos;
    }

    public void setImpuestos(float impuestos) {
        this.impuestos = impuestos;
    }
    
}
