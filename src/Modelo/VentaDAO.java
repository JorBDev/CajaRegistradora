
package Modelo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author jorge
 */
public class VentaDAO extends Conexion{
    Connection con;
    Conexion cn = new Conexion();
    PreparedStatement ps;
    ResultSet rs;
    int r;
    
    public int idUltimaVenta(){
        int id = 0;
        String sql = "SELECT MAX(id) FROM venta";
        try {
            con = cn.getConexion();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            if (rs.next()) {
                id = rs.getInt(1);
            }
        } catch (SQLException e) {
            System.out.println(e.toString());
        }
        return id;
    }
    
    public int registrarVenta(Venta v){
        String sql = "INSERT INTO venta (cliente, vendedor, total, fecha) VALUES (?,?,?,?)";
        try {
            con = cn.getConexion();
            ps = con.prepareStatement(sql);
            ps.setString(1, v.getCliente());
            ps.setString(2, v.getVendedor());
            ps.setFloat(3, v.getTotal());
            ps.setDate(4, v.getFecha());
            ps.execute();
        } catch (SQLException e) {
            System.out.println(e.toString());
        }finally{
            try {
                con.close();
            } catch (SQLException e) {
                System.out.println(e.toString());
            }
        }
        return r;
    }
    
    public int registrarDetalle(Detalle Dv){
       String sql = "INSERT INTO detalle (id_producto, cantidad, precio_total, id_venta) VALUES (?,?,?,?)";
       
        try {
            con = cn.getConexion();
            ps = con.prepareStatement(sql);
            ps.setInt(1, Dv.getId_producto());
            ps.setInt(2, Dv.getCantidad());
            ps.setDouble(3, Dv.getPrecioTotal());
            ps.setInt(4, Dv.getId_venta());
            ps.execute();
        } catch (SQLException e) {
            System.out.println(e.toString());
        }finally{
            try {
                con.close();
            } catch (SQLException e) {
                System.out.println(e.toString());
            }
        }
        return r;
    }
    
    public boolean actualizarCantidad(int id, int cant){
        String sql = "UPDATE producto SET cantidad = ? WHERE id = ?";
        try {
            con = cn.getConexion();
            ps = con.prepareStatement(sql);
            ps.setInt(1,cant);
            ps.setInt(2, id);
            ps.execute();
            return true;
        } catch (SQLException e) {
            System.out.println(e.toString());
            return false;
        }
    }
    
    public List listarventas(){
       List<Venta> ListaVenta = new ArrayList();
       String sql = "SELECT c.id AS id_cli, c.nombre, v.* FROM clientes c INNER JOIN venta v ON c.id = v.cliente";
       try {
           con = cn.getConexion();
           ps = con.prepareStatement(sql);
           rs = ps.executeQuery();
           while (rs.next()) {               
               Venta vent = new Venta();
               vent.setId(rs.getInt("id"));
               vent.setCliente(rs.getString("nombre"));
               vent.setVendedor(rs.getString("vendedor"));
               vent.setTotal(rs.getFloat("total"));
               ListaVenta.add(vent);
           }
       } catch (SQLException e) {
           System.out.println(e.toString());
       }
       return ListaVenta;
   }
    public Venta buscarVenta(int id){
        Venta cl = new Venta();
        String sql = "SELECT * FROM venta WHERE id = ?";
        try {
            con = cn.getConexion();
            ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            rs = ps.executeQuery();
            if (rs.next()) {
                cl.setId(rs.getInt("id"));
                cl.setCliente(rs.getString("cliente"));
                cl.setTotal(rs.getFloat("total"));
                cl.setVendedor(rs.getString("vendedor"));
                cl.setFecha(rs.getDate("fecha"));
            }
        } catch (SQLException e) {
            System.out.println(e.toString());
        }
        return cl;
    }
    
    public static void main(String[] args) {
        VentaDAO prueba = new VentaDAO();
        java.util.Date d = new java.util.Date();
        java.sql.Date fecha = new java.sql.Date(d.getTime());
        Venta venta = new Venta("Jhon", "Jorge", 3000, fecha);
        //prueba.registrarVenta(venta); exito
        //System.out.println(prueba.idUltimaVenta()); exito
        Detalle detalle = new Detalle(1, 3, 4000, 3);
        //prueba.registrarDetalle(detalle); exito
        //prueba.actualizarCantidad(1, 100); exito
        //venta = prueba.buscarVenta(1); exito
        System.out.println("id: "+venta.getId());
        System.out.println("cliente: "+venta.getCliente());
        System.out.println("vendedor: "+venta.getVendedor());
        System.out.println("total: "+venta.getTotal());
        System.out.println("fecha: "+venta.getFecha());

    }
    

}
