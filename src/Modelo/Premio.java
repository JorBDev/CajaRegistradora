package Modelo;

public class Premio {
    private int id;
    private String premio;
    private float precio;

    public Premio() {
        
    }
    
    public Premio(int id, String premio, float precio) {
        this.id = id;
        this.premio = premio;
        this.precio = precio;
    }

    public Premio(String premio, float precio) {
        this.premio = premio;
        this.precio = precio;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getPremio() {
        return premio;
    }

    public void setPremio(String premio) {
        this.premio = premio;
    }

    public float getPrecio() {
        return precio;
    }

    public void setPrecio(float precio) {
        this.precio = precio;
    }
    
    
    
}
