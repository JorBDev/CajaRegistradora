
package Modelo;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.JTextArea;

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
        String sql = "INSERT INTO venta (id_cliente, id_vendedor, total, fecha, numero, impuestos) VALUES (?,?,?,?,?,?)";
        
        try {
            con = cn.getConexion();
            ps = con.prepareStatement(sql);
            ps.setInt(1, v.getId_cliente());
            ps.setInt(2, v.getId_vendedor());
            ps.setFloat(3, v.getTotal());
            ps.setDate(4, v.getFecha());
            ps.setInt(5,v.getNumero());
            ps.setFloat(6, v.getImpuestos());
            
            System.out.println("query: "+sql);
            System.out.println("paremtros: "+ps.getParameterMetaData());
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
    
    public List listarDetallesVenta(int idVenta){
       List<Detalle> listaDetalle = new ArrayList();
       String sql = "SELECT  nombre, p.precio, d.cantidad, precio_total FROM detalle d INNER JOIN producto p on d.id_producto = p.id WHERE id_venta = ?";
       try {
           con = cn.getConexion();
           ps = con.prepareStatement(sql);
           ps.setInt(1,idVenta);
           rs = ps.executeQuery();
           while (rs.next()) {               
               Detalle d = new Detalle();
               d.setNombre(rs.getString("nombre"));
               d.setPrecio(rs.getFloat("precio"));
               d.setCantidad(rs.getInt("cantidad"));
               d.setPrecioTotal(rs.getFloat("precio_total"));
               listaDetalle.add(d);
           }
       } catch (SQLException e) {
           System.out.println(e.toString());
       }
       return listaDetalle;
    }
    
    public List listarVentas(Date fecha){
       List<VentasHoy> ListaVenta = new ArrayList();
       String sql = "SELECT v.id, c.cedula, c.nombre as cliente, u.nombre as vendedor, v.total, v.fecha FROM venta v "
               + "INNER JOIN usuario u on v.id_vendedor = u.id INNER JOIN cliente c on v.id_cliente = c.id WHERE v.fecha = ?";
       try {
           con = cn.getConexion();
           ps = con.prepareStatement(sql);
           ps.setDate(1, fecha);
           rs = ps.executeQuery();
           while (rs.next()) {               
               VentasHoy vent = new VentasHoy();
               vent.setId(rs.getInt("id"));
               vent.setCedula(rs.getString("cedula"));
               vent.setCliente(rs.getString("cliente"));
               vent.setVendedor(rs.getString("vendedor"));
               vent.setTotal(rs.getFloat("total"));
               vent.setFecha(rs.getDate("fecha"));
               ListaVenta.add(vent);
           }
       } catch (SQLException e) {
           System.out.println(e.toString());
       }
       return ListaVenta;
   }
    
    public List listarVentas(Date fecha, Date fechaFin){
       List<VentasHoy> ListaVenta = new ArrayList();
       String sql = "SELECT v.id, c.cedula, c.nombre as cliente, u.nombre as vendedor, v.total, v.fecha FROM venta v "
               + "INNER JOIN usuario u on v.id_vendedor = u.id INNER JOIN cliente c on v.id_cliente = c.id WHERE v.fecha BETWEEN ? AND ?";
       try {
           con = cn.getConexion();
           ps = con.prepareStatement(sql);
           ps.setDate(1, fecha);
           ps.setDate(2, fechaFin);
           rs = ps.executeQuery();
           while (rs.next()) {               
               VentasHoy vent = new VentasHoy();
               vent.setId(rs.getInt("id"));
               vent.setCedula(rs.getString("cedula"));
               vent.setCliente(rs.getString("cliente"));
               vent.setVendedor(rs.getString("vendedor"));
               vent.setTotal(rs.getFloat("total"));
               vent.setFecha(rs.getDate("fecha"));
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
                cl.setId_cliente(rs.getInt("cliente"));
                cl.setTotal(rs.getFloat("total"));
                cl.setId_vendedor(rs.getInt("vendedor"));
                cl.setFecha(rs.getDate("fecha"));
            }
        } catch (SQLException e) {
            System.out.println(e.toString());
        }
        return cl;
    }
    
    public void imprimir(Cliente cliente, String vendedor,String fecha, String fechaVencimiento, int numeroFactura, List<Producto> productosFactura, float iva, float total) {
        //java.util.Date d = new java.util.Date();
        //java.sql.Date fecha = new java.sql.Date(d.getTime());
        System.out.println("imprimir;"+cliente.getNombre());
        Factura factura = new Factura(cliente,vendedor, fecha, fechaVencimiento, numeroFactura, productosFactura, iva, total);
        factura.crearFactura();
        
        //parametros: Cliente cliente, String vendedor, Float totalPagar, Float totalCancelado, List<Producto> productosFactura
        /*String descripcion = "\n\n";  
        descripcion += "\tTIENDA NISSA | NIT: 73007676\t\n";
        descripcion += "\tCALLE: CR32-71\n";
        descripcion += "\tTELEFONO: 3235858142\n";
        descripcion += "\tWHATSAPP: 3001533927\n";
        descripcion += "\tFECHA: "+fecha+"\n";
        descripcion += "--------------------------------------------------------------------------------------\n";
        descripcion += "UNIDAD \tDESCRIPCION  \tVALOR\n";
        for(Producto p: productosFactura){
            descripcion += p.getCantidad()+"\t"+p.getNombre()+"  \t\t"+p.getPrecio()+"\n";
        }
        descripcion += "--------------------------------------------------------------------------------------\n";
        descripcion += "\t\t\tTotal: "+totalPagar+"\n";
        descripcion += "Cancelado: "+totalCancelado+"\tDevuelto: "+(totalCancelado - totalPagar)+"\n\n";
        descripcion += "Cliente: "+cliente+"\n";
        descripcion += "Vendedor: "+vendedor+"\n";
        
        JOptionPane.showMessageDialog(null, new JTextArea(descripcion),"Factura", JOptionPane.PLAIN_MESSAGE);*/
    }
    
    // Consulta del contador de factura:
    
    public boolean setContadorFactura() {
        try {
            // Aumentar el contador de facturas
            con = cn.getConexion();
            ps = con.prepareStatement("UPDATE contador_facturas SET numero = numero + 1");
            ps.execute();
            return true;
        } catch (SQLException e) {
            System.out.println(e.toString());
            return false;
        }
    }
    
    public int getContadorFactura() {
       int factura = 0;
        try {
            // Consultar el valor actual del contador
            con = cn.getConexion();
            ps = con.prepareStatement("SELECT numero FROM contador_facturas");
            rs = ps.executeQuery();
            if (rs.next()) {
                factura = rs.getInt("numero");
            }
        } catch (SQLException e) {
            System.out.println(e.toString());
        }
        return factura;
    }
}
