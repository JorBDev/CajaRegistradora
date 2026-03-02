
package Modelo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javafx.scene.control.Alert;


public class PremioDAO extends Conexion{
    Connection con;
    Conexion cn = new Conexion();
    PreparedStatement ps;
    ResultSet rs;
    int r;
    
    public boolean registrar(Premio p){
        String sql = "INSERT INTO premio ( premio, precio) VALUES (?,?)";
        
        try {
            con = cn.getConexion();
            ps = con.prepareStatement(sql);
            ps.setString(1, p.getPremio());
            ps.setFloat(2, p.getPrecio());
            ps.execute();
            return true;
        } catch (SQLException e) {
            System.out.println(e.toString());
        }finally{
            try {
                con.close();
            } catch (SQLException e) {
                System.out.println(e.toString());
            }
        }
        return false;
    }
    
    // =========== METODO MODIFICAR
    public boolean modificar (Premio p){
        PreparedStatement ps = null;
        Connection con = getConexion();
        String sql = "update premio set premio=?, precio=? where id=?";
        try{
            ps = con.prepareStatement(sql);
            ps.setString(1, p.getPremio());
            ps.setFloat(2, p.getPrecio());
            ps.setInt(3, p.getId());
            ps.execute();
            con.close();
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Información");
            alert.setHeaderText(null);
            alert.setContentText("Premio Modificado");
            alert.showAndWait();
            return true;
        }catch(SQLException e){
            System.err.println(e);
            return false;
        }
    } //------------ FIN MODIFICAR 
    
    // =========== METODO ELIMINAR
    public boolean eliminar (Premio p){
        PreparedStatement ps = null;
        Connection con = getConexion();
        String sql = "delete from premio where id=?";
        try{
            ps = con.prepareStatement(sql);
            ps.setInt(1, p.getId());
            ps.execute();
            con.close();
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Información");
            alert.setHeaderText(null);
            alert.setContentText("Premio Eliminado");
            alert.showAndWait();
            return true;
        }catch(SQLException e){
            System.err.println(e);
            return false;
        }
    } //------------ FIN eliminar 
    
    // =========== METODO PARA LISTAR LOS PREMIO
    public List ListarPremios(){
       List<Premio> Lista = new ArrayList();
       String sql = "SELECT * FROM premio";
       try {
           Connection con = getConexion();
           PreparedStatement ps = con.prepareStatement(sql);
           ResultSet rs = ps.executeQuery();
           while (rs.next()) {               
               Premio p = new Premio();
               p.setId(rs.getInt("id"));
               p.setPremio(rs.getString("premio"));
               p.setPrecio(rs.getFloat("precio"));
               Lista.add(p);
           }
       } catch (SQLException e) {
           System.out.println(e.toString());
       }
       return Lista;
   }
}
