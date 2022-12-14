
package Modelo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 *
 * @author jorge
 */
public class ProductoDAO extends Conexion{
    // =========== METODO REGISTRAR
    public boolean registrar (Producto p){
        PreparedStatement ps = null;
        Connection con = getConexion();
        String sql = "insert into producto (nombre, referencia, precio, cantidad) values (?,?,?,?)";
        try{
            ps = con.prepareStatement(sql);
            ps.setString(1, p.getNombre());
            ps.setString(2, p.getReferencia());
            ps.setFloat(3, p.getPrecio());
            ps.setInt(4, p.getCantidad());
            ps.execute();
            con.close();
            return true;
        }catch(SQLException e){
            System.err.println(e);
            return false;
        }
        
    } //------------ FIN REGISTRAR 
    
    // =========== METODO MODIFICAR
    public boolean modificar (Producto p){
        PreparedStatement ps = null;
        Connection con = getConexion();
        String sql = "update producto set nombre=?, referencia=?, precio=?, cantidad =? where id=?";
        try{
            ps = con.prepareStatement(sql);
            ps.setString(1, p.getNombre());
            ps.setString(2, p.getReferencia());
            ps.setFloat(3, p.getPrecio());
            ps.setInt(4, p.getCantidad());
            ps.setInt(5, p.getId());
            ps.execute();
            con.close();
            return true;
        }catch(SQLException e){
            System.err.println(e);
            return false;
        }
    } //------------ FIN MODIFICAR 
    
    // =========== METODO ELIMINAR
    public boolean eliminar (Producto p){
        PreparedStatement ps = null;
        Connection con = getConexion();
        String sql = "delete from producto where id=?";
        try{
            ps = con.prepareStatement(sql);
            ps.setInt(1, p.getId());
            ps.execute();
            con.close();
            return true;
        }catch(SQLException e){
            System.err.println(e);
            return false;
        }
    } //------------ FIN eliminar 
    
    
    // =========== METODO BUSCAR
    public boolean buscar (Producto p){
        PreparedStatement ps = null;
        Connection con = getConexion();
        ResultSet rs = null;
        String sql = "select * from producto where id=?";
        try{
            ps = con.prepareStatement(sql);
            ps.setInt(1, p.getId());
            rs = ps.executeQuery();
            if(rs.next()){
                p.setId(Integer.parseInt(rs.getString("id"))); 
                p.setNombre(rs.getString("nombre"));
                p.setReferencia(rs.getString("referencia"));
                p.setPrecio(Float.parseFloat(rs.getString("precio"))); 
                p.setCantidad(Integer.parseInt(rs.getString("cantidad"))); 
                con.close();
                return true;
            }
            con.close();
            return false;
        }catch(SQLException e){
            System.err.println(e);
            return false;
        }
    } //------------ FIN BUSCAR 
}
