/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package Controlador;

import Modelo.Detalle;
import Modelo.Producto;
import Modelo.ProductoDAO;
import Modelo.Usuario;
import Modelo.Venta;
import Modelo.VentaDAO;
import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.collections.ListChangeListener;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import javax.swing.JOptionPane;

/**
 * FXML Controller class
 *
 * @author jorge
 */
public class NuevaVentaController implements Initializable {

    @FXML
    private TextField txtReferencia;
    @FXML
    private TextField txtCantidad;
    @FXML
    private TextField txtCantidadExistente;
    @FXML
    private ImageView btnBuscarReferencia;
    @FXML
    private TextField txtDescripcion;
    @FXML
    private TextField txtPrecio;
    @FXML
    private Button btnAgregarProducto;
    @FXML
    private Button btnEliminarProducto;
    @FXML
    private TableView<Producto> tablaFactura;
    @FXML
    private TextField txtNombreCliente;
    @FXML
    private TextField txtTotalCancelado;
    @FXML
    private Label labelTotalPagar;
    @FXML
    private ImageView crearFactura;
    @FXML
    private TextField txtBuscarProducto;
    @FXML
    private TableView<Producto> tablaProductosBuscados;
    @FXML
    private ImageView btnBuscarProducto;
    @FXML
    private TableColumn<Producto, String> columnaReferencia;
    @FXML
    private TableColumn<Producto, String> columnaDescripcion;
    @FXML
    private TableColumn<Producto, Integer> columnaCantidad;
    @FXML
    private TableColumn<Producto, Float> columnaPrecioUnidad;
    @FXML
    private TableColumn<Producto, Float> columnaPrecioTotal;
    @FXML
    private TableColumn<Producto, String> columnaDescripcion2;
    @FXML
    private TableColumn<Producto, Integer> columnaCantidad2;
    @FXML
    private TableColumn<Producto, Float> columnaPrecio2;
    @FXML
    private TableColumn<Producto, String> columnaReferencia2;
    
    private ObservableList<Producto> productosFactura;
    private Producto p;
    private Usuario usuario;
    AnchorPane vistaNuevaVenta;
    
    private void setUsuario(Usuario usuario){
        this.usuario = usuario;
    }
    private void setVistaNuevaVenta( AnchorPane vistaNuevaVenta){
        this.vistaNuevaVenta = vistaNuevaVenta;
    }
    public void inicializarAtributos(Usuario usuario, AnchorPane vistaNuevaVenta){
        setUsuario(usuario);
        setVistaNuevaVenta(vistaNuevaVenta);
        //System.out.println("vistaNuevaVenta es visible: "+this.vistaNuevaVenta.isVisible());
    }

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL location, ResourceBundle resources) {
        inicializarTablas();
        productosFactura = FXCollections.observableArrayList();
        tablaFactura.setItems(productosFactura);
        
        // Seleccionar las tuplas de la tabla de las personas
        final ObservableList<Producto> tablaPersonaSel = tablaFactura.getSelectionModel().getSelectedItems();
        tablaPersonaSel.addListener(selectorTablaFactura);
    }    
    
    /**
     * Listener de la tabla personas
     */
    private final ListChangeListener<Producto> selectorTablaFactura =
            (ListChangeListener.Change<? extends Producto> c) -> {
                ponerProductoSeleccionado();
            };
    
    /**
     * Método para poner en los textFields la tupla que selccionemos
     */
    private void ponerProductoSeleccionado() {
        p = getTablaFacturaSeleccionado();
        if(p == null) return;
        Producto producto = new ProductoDAO().buscar(p.getReferencia());
        
        txtCantidadExistente.setText(producto.getCantidad()+"");
        txtReferencia.setText(p.getReferencia());
        txtDescripcion.setText(p.getNombre());
        txtCantidad.setText(p.getCantidad()+"");
        txtPrecio.setText(p.getPrecio()+"");
    }
    
    /**
     * PARA SELECCIONAR UNA CELDA DE LA TABLA "tablaFactura"
     * @return 
     */
    public Producto getTablaFacturaSeleccionado() {
        if (tablaFactura != null) {
            List<Producto> tabla = tablaFactura.getSelectionModel().getSelectedItems();
            if (tabla.size() == 1) {
                final Producto competicionSeleccionada = tabla.get(0);
                return competicionSeleccionada;
            }
        }
        return null;
    }

    @FXML
    private void buscarReferenciaEnter(KeyEvent event) {
        if(event.getCode() == KeyCode.ENTER)
            buscarProductoReferencia();
    }

    @FXML
    private void buscarReferencia(MouseEvent event) {
        buscarProductoReferencia();
    }
    
    private void buscarProductoReferencia() {
        String referencia = txtReferencia.getText();
        if(!referencia.equals("")){
            p = new ProductoDAO().buscar(referencia);
            if(p == null) {
                limpiarFormulario();
                return;
            }
            
            final int indiceProducto = indiceProducto();
            if(indiceProducto != -1){
                if(productosFactura.get(indiceProducto).getCantidad() == p.getCantidad()){
                    JOptionPane.showMessageDialog(null, "Este producto no tiene unidades disponibles");
                }
            }
            
            // Agregamos el producto en los campo
            
            if(indiceProducto == -1){
                txtCantidadExistente.setText(p.getCantidad()+"");
            }else{
                int cantidad = productosFactura.get(indiceProducto).getCantidad();
                txtCantidadExistente.setText((p.getCantidad() - cantidad)+"");
            }
            txtDescripcion.setText(p.getNombre());
            txtCantidad.setText("1");
            txtPrecio.setText(p.getPrecio()+"");
        }
    }
    
    private void limpiarFormulario() {
        txtDescripcion.setText("");
        txtCantidad.setText("");
        txtPrecio.setText("");
        txtCantidadExistente.setText("");
    }
    
    @FXML
    private void txtCantidadEnter(KeyEvent event) {
        if(event.getCode() == KeyCode.ENTER)
            agregarProductoFactura();
    }

    @FXML
    private void agregarProducto(ActionEvent event) {
        agregarProductoFactura();
    }
    
    // AGREGAR PRODUCTO A LA FACTURA
    private void agregarProductoFactura(){
        if(p == null) return;
        if(!txtCantidad.getText().equals("") || !txtDescripcion.getText().equals("") || !txtCantidadExistente.getText().equals("") 
                || !txtPrecio.getText().equals("")){
            final int cantidad = Integer.parseInt(txtCantidad.getText());
            if(cantidad > 0){
                if(!(cantidad > Integer.parseInt(txtCantidadExistente.getText()) )){
                    
                    final int indiceProducto = indiceProducto();
                    if(indiceProducto == -1){
                        p.setCantidad(cantidad);
                        p.setPrecioTotal(p.getCantidad() * p.getPrecio());
                        productosFactura.add(p);
                    }else{
                        // Si es diferente de -1 significa que el producto a agregar es un producto seleccionado de la tabla y no uno buscado por la referencia. 
                        // Es decir, la cantidad no se va a sumar si no que se va a modificar por una nueva.
                        if(productosFactura.indexOf(p) != -1){ 
                            p.setCantidad(cantidad);
                        }else{
                            p.setCantidad(cantidad+productosFactura.get(indiceProducto).getCantidad());
                        }
                        p.setPrecioTotal(p.getCantidad() * p.getPrecio());
                        productosFactura.set(indiceProducto, p);
                    }
                    totalPagar();
                    
                    // limpiamos el formulario
                    txtReferencia.setText("");
                    limpiarFormulario();
                }else{
                    if(txtCantidadExistente.getText().equals("0")){
                        JOptionPane.showMessageDialog(null, "No Hay Más Unidades Disponibles");
                    }else{
                        JOptionPane.showMessageDialog(null, "Cantidad Mayor a la Existente");
                    }
                }
            }else{
                JOptionPane.showMessageDialog(null, "La Cantidad Tiene Que Ser Mayor a 0");
            }
        }
    }
    
    // Retorna el indice del producto dentro del arraylist productosFactura
    private int indiceProducto(){
        int indiceProducto = -1;
        for (int i = 0; i < productosFactura.size(); i++){
            Producto producto = productosFactura.get(i);
            if (producto.getId() == p.getId() && producto.getReferencia().equals(p.getReferencia())){
                indiceProducto = i;
                break;
            }
        }
        return indiceProducto;
    }
    
    // Genera y muestra el Total a pagar
    private void totalPagar() {
        float totalPagar = 0;
        for(Producto pro: productosFactura){
            totalPagar += pro.getPrecioTotal();
        }
        labelTotalPagar.setText(""+totalPagar);
    }

    @FXML
    private void eliminarProducto(ActionEvent event) {
        Producto producto = getTablaFacturaSeleccionado();
        if(producto != null){
            final int indice = productosFactura.indexOf(producto);
            productosFactura.remove(indice);
            limpiarFormulario();
            totalPagar();
        }else{
            JOptionPane.showMessageDialog(null, "Seleccione un producto");
        }
    }

    @FXML
    private void buscarProductoEnter(KeyEvent event) {
        if(event.getCode() == KeyCode.ENTER)
            buscarProductoNombre();
    }

    @FXML
    private void buscarProducto(MouseEvent event) {
        buscarProductoNombre();
    }
    
    private void buscarProductoNombre(){
        String nombre = txtBuscarProducto.getText();
        if(!nombre.equals("")){
            ObservableList<Producto> productos = FXCollections.observableArrayList(new ProductoDAO().buscarNombre(txtBuscarProducto.getText()));
            tablaProductosBuscados.setItems(productos);
            for(Producto p: productos){
                System.out.println("nombre:" + p.getNombre());
            }
        }
    }
    
    private void inicializarTablas() {
        // Tabla Factura
        columnaDescripcion.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        columnaReferencia.setCellValueFactory(new PropertyValueFactory<>("referencia"));
        columnaPrecioUnidad.setCellValueFactory(new PropertyValueFactory<>("precio"));
        columnaPrecioTotal.setCellValueFactory(new PropertyValueFactory<>("precioTotal"));
        columnaCantidad.setCellValueFactory(new PropertyValueFactory<>("cantidad"));
        // Tabla Busqueda de Productos
        columnaDescripcion2.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        columnaReferencia2.setCellValueFactory(new PropertyValueFactory<>("referencia"));
        columnaPrecio2.setCellValueFactory(new PropertyValueFactory<>("precio"));
        columnaCantidad2.setCellValueFactory(new PropertyValueFactory<>("cantidad"));
    }

    @FXML
    private void crearFacturaEnter(KeyEvent event) {
        if(event.getCode() == KeyCode.ENTER)
            crearFactura();
    }
    @FXML
    private void crearFactura(MouseEvent event) {
        crearFactura();
    }
    
    private void crearFactura(){
        if(productosFactura.size() == 0) {
            JOptionPane.showMessageDialog(null, "No Hay Productos Agregados");
            return;
        }
        Float totalCancelado = null;
        if(txtTotalCancelado.getText().equals("")){
            JOptionPane.showMessageDialog(null, "El Campo Total Cancelado no Puede ir Vacío");
            return;
        }else{
            totalCancelado = Float.valueOf(txtTotalCancelado.getText());
            Float totalPagar = Float.valueOf(labelTotalPagar.getText());
            
            if(totalCancelado < totalPagar){
                JOptionPane.showMessageDialog(null, "El Total a Cancelar no Puede Ser Menor al Total a Pagar");
                return;
            }else {
                JOptionPane.showMessageDialog(null, "El Devuelto es: "+(totalCancelado - totalPagar));
            }
        }
        
        System.out.println("vistaNuevaVenta: ");
        Stage myStage = (Stage) this.crearFactura.getScene().getWindow();
        myStage.close();
        /*registrarVenta();
        registrarDetalle(totalCancelado);
        actualizarCantidad();
        limpiarTablaFactura();
        limpiarTodosLosCampos();*/
    }
    private void registrarVenta() {
        VentaDAO vDao = new VentaDAO();
        Venta v = new Venta();
        
        java.util.Date d = new java.util.Date();
        java.sql.Date fecha = new java.sql.Date(d.getTime());
        
        String cliente = "Cliente Ocasional";
        if(!txtNombreCliente.getText().equals(""))
            cliente = txtNombreCliente.getText();
        
        v.setCliente(cliente);
        v.setVendedor(usuario.getNombre());
        v.setTotal(Float.parseFloat(labelTotalPagar.getText()));
        v.setFecha(fecha);
        vDao.registrarVenta(v);
        
    }

    private void registrarDetalle(Float cancelado) {
        VentaDAO vDao = new VentaDAO();
        int id = vDao.idUltimaVenta();
        Detalle detalleVenta = new Detalle();
        for (Producto pro: productosFactura) {
            detalleVenta.setId_producto(pro.getId());
            detalleVenta.setCantidad(pro.getCantidad());
            detalleVenta.setPrecioTotal(pro.getPrecioTotal());
            detalleVenta.setId_venta(id);
            vDao.registrarDetalle(detalleVenta);

        }
        
        String cliente = "Cliente Ocasional";
        if(!txtNombreCliente.getText().equals(""))
            cliente = txtNombreCliente.getText();
        String vendedor = usuario.getNombre();
        Float totalPagar = Float.valueOf(labelTotalPagar.getText());
        
        vDao.imprimir(cliente, vendedor, totalPagar,cancelado, productosFactura);
        //int cliente = Integer.parseInt(txtIdCV.getText());
        //vdao.pdfV(id, cliente, Totalpagar, LabelVendedor.getText());
    }
    
    private void actualizarCantidad() {
        VentaDAO vDao = new VentaDAO();
        ProductoDAO pDao = new ProductoDAO();
        for (Producto pro: productosFactura) {
            int id = pro.getId();
            int cantidad = pro.getCantidad();
            pro = pDao.buscar(pro.getReferencia());
            int cantidadActual = pro.getCantidad() - cantidad;
            vDao.actualizarCantidad(id, cantidadActual);
        }
    }
    
    private void limpiarTablaFactura(){
        productosFactura.clear();
    }
    
    private void limpiarTodosLosCampos(){
        limpiarFormulario();
        txtReferencia.setText("");
        txtNombreCliente.setText("");
        txtTotalCancelado.setText("");
        labelTotalPagar.setText("0");
    }
    
}
