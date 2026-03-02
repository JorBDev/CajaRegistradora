/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javafx.scene.control.Alert;
import javax.swing.JOptionPane;

/**
 *
 * @author jorge
 */
public class ClienteDAO extends Conexion {
    // =========== METODO REGISTRAR
    public boolean registrar (Cliente c){
        PreparedStatement ps = null;
        Connection con = getConexion();
        String sql = "insert into cliente (nombre, cedula, puntos, telefono, ciudad, barrio, correo) values (?,?,?,?,?,?,?)";
        try{
            ps = con.prepareStatement(sql);
            ps.setString(1, c.getNombre());
            ps.setString(2, c.getCedula());
            ps.setFloat(3, 0);
            ps.setString(4, c.getTelefono());
            ps.setString(5, c.getCiudad());
            ps.setString(6, c.getBarrio());
            ps.setString(7, c.getCorreo());
            ps.execute();
            con.close();
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Información");
            alert.setHeaderText(null);
            alert.setContentText("Cliente Agregado");
            alert.showAndWait();
            return true;
        }catch(SQLException e){
            System.err.println(e);
            return false;
        }
        
    } //------------ FIN REGISTRAR 
    
    // =========== METODO MODIFICAR
    public boolean modificar (Cliente c){
        PreparedStatement ps = null;
        Connection con = getConexion();
        String sql = "update cliente set nombre=?, cedula=?, puntos=?, telefono=?, ciudad=?, barrio=?, correo=? where id=?";
        try{
            ps = con.prepareStatement(sql);
            ps.setString(1, c.getNombre());
            ps.setString(2, c.getCedula());
            ps.setFloat(3, c.getPuntos());
            ps.setString(4, c.getTelefono());
            ps.setString(5, c.getCiudad());
            ps.setString(6, c.getBarrio());
            ps.setString(7, c.getCorreo());
            ps.setInt(8, c.getId());
            ps.execute();
            con.close();
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Información");
            alert.setHeaderText(null);
            alert.setContentText("Cliente Modificado");
            alert.showAndWait();
            return true;
        }catch(SQLException e){
            System.err.println(e);
            return false;
        }
    } //------------ FIN MODIFICAR 
    
    // =========== METODO MODIFICAR
    public boolean modificarPuntos (Cliente c){
        PreparedStatement ps = null;
        Connection con = getConexion();
        String sql = "update cliente set puntos=? where id=?";
        try{
            ps = con.prepareStatement(sql);
            ps.setFloat(1, c.getPuntos());
            ps.setInt(2, c.getId());
            ps.execute();
            con.close();
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Información");
            alert.setHeaderText(null);
            alert.setContentText("Premio reclamado correctamente por "+c.getNombre());
            alert.showAndWait();
            return true;
        }catch(SQLException e){
            System.err.println(e);
            return false;
        }
    } //------------ FIN MODIFICAR 

    
    // =========== METODO ELIMINAR
    public boolean eliminar (Cliente c){
        PreparedStatement ps = null;
        Connection con = getConexion();
        String sql = "delete from cliente where id=?";
        try{
            ps = con.prepareStatement(sql);
            ps.setInt(1, c.getId());
            ps.execute();
            con.close();
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Información");
            alert.setHeaderText(null);
            alert.setContentText("Cliente Eliminado");
            alert.showAndWait();
            return true;
        }catch(SQLException e){
            System.err.println(e);
            return false;
        }
    } //------------ FIN eliminar 
    
    
    // =========== METODO BUSCAR
    public Cliente buscar (String cedula){
        PreparedStatement ps = null;
        Connection con = getConexion();
        ResultSet rs = null;
        String sql = "select * from cliente where cedula=?";
        Cliente c = new Cliente();
        try{
            ps = con.prepareStatement(sql);
            ps.setString(1, cedula);    
            rs = ps.executeQuery();
            if(rs.next()){
                c.setId(Integer.parseInt(rs.getString("id"))); 
                c.setNombre(rs.getString("nombre"));
                c.setCedula(rs.getString("cedula"));
                c.setPuntos(Float.parseFloat(rs.getString("puntos"))); 
                c.setTelefono(rs.getString("telefono"));
                c.setCiudad(rs.getString("ciudad"));
                c.setBarrio(rs.getString("barrio"));
                c.setCorreo(rs.getString("correo"));
                con.close();
                return c;
            }
            con.close();
            JOptionPane.showMessageDialog(null, "Cedula Erronea");
            return null;
        }catch(SQLException e){
            System.err.println(e);
            return null;
        }
    } //------------ FIN BUSCAR 
    
    // =========== METODO BUSCAR POR NOMBRE
    public List buscarNombre (String nombre){
        List<Cliente> lista = new ArrayList();
        PreparedStatement ps = null;
        Connection con = getConexion();
        ResultSet rs = null;
        String sql = "select * from cliente where nombre like ? ";
        
        try{
            ps = con.prepareStatement(sql);
            ps.setString(1, "%"+nombre+"%");
            
            rs = ps.executeQuery();
            while (rs.next()) {               
               Cliente c = new Cliente();
               c.setId(rs.getInt("id"));
               c.setNombre(rs.getString("nombre"));
               c.setCedula(rs.getString("cedula"));
               c.setPuntos(rs.getFloat("puntos"));
               c.setTelefono(rs.getString("telefono"));
               c.setCiudad(rs.getString("ciudad"));
               c.setBarrio(rs.getString("barrio"));
               c.setCorreo(rs.getString("correo"));
               lista.add(c);
            }
            con.close();
            return lista;
        }catch(SQLException e){
            System.err.println(e);
            return null;
        }
    } //------------ FIN BUSCAR POR NOMBRE
    
    // =========== METODO PARA LISTAR LOS PRODUCTOS
    public List ListarClientes(){
       List<Cliente> Lista = new ArrayList();
       String sql = "SELECT * FROM cliente";
       try {
           Connection con = getConexion();
           PreparedStatement ps = con.prepareStatement(sql);
           ResultSet rs = ps.executeQuery();
           while (rs.next()) {               
               Cliente c = new Cliente();
               c.setId(rs.getInt("id"));
               c.setNombre(rs.getString("nombre"));
               c.setCedula(rs.getString("cedula"));
               c.setPuntos(rs.getFloat("puntos"));
               c.setTelefono(rs.getString("telefono"));
               c.setCiudad(rs.getString("ciudad"));
               c.setBarrio(rs.getString("barrio"));
               c.setCorreo(rs.getString("correo"));
               Lista.add(c);
           }
       } catch (SQLException e) {
           System.out.println(e.toString());
       }
       return Lista;
   }
}
