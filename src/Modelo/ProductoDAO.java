
package Modelo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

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
            JOptionPane.showMessageDialog(null, "Producto Agregado");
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
            JOptionPane.showMessageDialog(null, "Producto Modificado");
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
            JOptionPane.showMessageDialog(null, "Producto Eliminado");
            return true;
        }catch(SQLException e){
            System.err.println(e);
            return false;
        }
    } //------------ FIN eliminar 
    
    
    // =========== METODO BUSCAR
    public Producto buscar (String referencia){
        PreparedStatement ps = null;
        Connection con = getConexion();
        ResultSet rs = null;
        String sql = "select * from producto where referencia=?";
        Producto p = new Producto();
        try{
            ps = con.prepareStatement(sql);
            ps.setString(1, referencia);
            rs = ps.executeQuery();
            if(rs.next()){
                p.setId(Integer.parseInt(rs.getString("id"))); 
                p.setNombre(rs.getString("nombre"));
                p.setReferencia(rs.getString("referencia"));
                p.setPrecio(Float.parseFloat(rs.getString("precio"))); 
                p.setCantidad(Integer.parseInt(rs.getString("cantidad"))); 
                con.close();
                return p;
            }
            con.close();
            JOptionPane.showMessageDialog(null, "Referencia Erronea");
            return null;
        }catch(SQLException e){
            System.err.println(e);
            return null;
        }
    } //------------ FIN BUSCAR 
    
    // =========== METODO BUSCAR POR NOMBRE
    public List buscarNombre (String nombre){
        List<Producto> lista = new ArrayList();
        PreparedStatement ps = null;
        Connection con = getConexion();
        ResultSet rs = null;
        String sql = "select * from producto where nombre like ? ";
        
        try{
            ps = con.prepareStatement(sql);
            ps.setString(1, "%"+nombre+"%");
            
            rs = ps.executeQuery();
            while (rs.next()) {               
               Producto p = new Producto();
               p.setId(rs.getInt("id"));
               p.setNombre(rs.getString("nombre"));
               p.setReferencia(rs.getString("referencia"));
               p.setPrecio(rs.getFloat("precio"));
               p.setCantidad(rs.getInt("cantidad"));
               lista.add(p);
            }
            con.close();
            return lista;
        }catch(SQLException e){
            System.err.println(e);
            return null;
        }
    } //------------ FIN BUSCAR POR NOMBRE
    
    // =========== METODO PARA LISTAR LOS PRODUCTOS
    public List ListarProductos(){
       List<Producto> Lista = new ArrayList();
       String sql = "SELECT * FROM producto";
       try {
           Connection con = getConexion();
           PreparedStatement ps = con.prepareStatement(sql);
           ResultSet rs = ps.executeQuery();
           while (rs.next()) {               
               Producto p = new Producto();
               p.setId(rs.getInt("id"));
               p.setNombre(rs.getString("nombre"));
               p.setReferencia(rs.getString("referencia"));
               p.setPrecio(rs.getFloat("precio"));
               p.setCantidad(rs.getInt("cantidad"));
               Lista.add(p);
           }
       } catch (SQLException e) {
           System.out.println(e.toString());
       }
       return Lista;
   }
    
}
