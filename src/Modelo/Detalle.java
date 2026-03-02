
package Modelo;

/**
 *
 * @author jorge
 */
public class Detalle {
    private int id;
    private int id_producto;
    private int cantidad;
    private float precio_total;
    private int id_venta;
    // Atributos adicionales
    private String nombre;
    private float precio;

    public Detalle() {
    }

    public Detalle(int id, int id_producto, int cantidad, float precio_total, int id_venta) {
        this.id = id;
        this.id_producto = id_producto;
        this.cantidad = cantidad;
        this.precio_total = precio_total;
        this.id_venta = id_venta;
    }

    public Detalle(int id_producto, int cantidad, float precio_total, int id_venta) {
        this.id_producto = id_producto;
        this.cantidad = cantidad;
        this.precio_total = precio_total;
        this.id_venta = id_venta;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getId_producto() {
        return id_producto;
    }

    public void setId_producto(int id_producto) {
        this.id_producto = id_producto;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public float getPrecioTotal() {
        return precio_total;
    }

    public void setPrecioTotal(float precio_total) {
        this.precio_total = precio_total;
    }

    public int getId_venta() {
        return id_venta;
    }

    public void setId_venta(int id_venta) {
        this.id_venta = id_venta;
    }
    
    // Metodos Adicionales

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public float getPrecio() {
        return precio;
    }

    public void setPrecio(float precio) {
        this.precio = precio;
    }
    
}
