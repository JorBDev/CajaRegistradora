
package Modelo;

import Controlador.InventarioController;
import java.io.File;
import java.io.FileNotFoundException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Scanner;
import java.util.logging.Level;
import java.util.logging.Logger;
import javafx.scene.control.Alert;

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
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Información");
            alert.setHeaderText(null);
            alert.setContentText("Producto Agregado");
            alert.showAndWait();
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
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Información");
            alert.setHeaderText(null);
            alert.setContentText("Producto Modificado");
            alert.showAndWait();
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
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Información");
            alert.setHeaderText(null);
            alert.setContentText("Producto Eliminado");
            alert.showAndWait();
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
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Información");
            alert.setHeaderText(null);
            alert.setContentText("Referencia Erronea");
            alert.showAndWait();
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
    
    
   // =========== METODO PARA LISTAR LOS PRODUCTOS
    public boolean ExportarProductos(){
        // Cargar el archivo de texto
        File ruta = new File("resources/ruta.txt");
        Scanner scanner;
        try {
            scanner = new Scanner(ruta);
            String rutaArchivo="";
            while (scanner.hasNextLine()) {
                rutaArchivo = scanner.nextLine();
            }
            PreparedStatement ps = null;
            Connection con = getConexion();
            Date fechaHoraActual = new Date();
            SimpleDateFormat formato = new SimpleDateFormat("yyyy-MM-dd_HH-mm");
            String fechaHoraFormato = formato.format(fechaHoraActual);
            String rutaMasNombre = rutaArchivo+"Inventario_"+fechaHoraFormato+".csv";
            String sql = "SELECT 'Nombre','Referencia','Precio','Cantidad' "
                    + "UNION ALL SELECT nombre, referencia, precio, cantidad "
                    + "INTO OUTFILE '"+rutaMasNombre+"' "
                    + "FIELDS TERMINATED BY ';' ENCLOSED BY '' LINES TERMINATED BY '\\r\\n' FROM producto;";
            try{
                 ps = con.prepareStatement(sql);
                 ps.execute();
                 con.close();
                 Alert alert = new Alert(Alert.AlertType.INFORMATION);
                 alert.setTitle("Información");
                 alert.setHeaderText(null);
                 alert.setContentText("Inventario exportado correctamente");
                 alert.showAndWait();
                 return true;
             }catch(SQLException e){
                 System.err.println(e);
                 return false;
             }
            
        } catch (FileNotFoundException ex) {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Información");
            alert.setHeaderText(null);
            alert.setContentText("Ruta no econtrada");
            alert.showAndWait();
            Logger.getLogger(InventarioController.class.getName()).log(Level.SEVERE, null, ex);
       }
       return false;
   }
}
