/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package Controlador;

import Modelo.Cliente;
import Modelo.ClienteDAO;
import Modelo.Detalle;
import Modelo.Producto;
import Modelo.ProductoDAO;
import Modelo.Usuario;
import Modelo.Venta;
import Modelo.VentaDAO;
import java.net.URL;
import java.util.List;
import java.util.Optional;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.collections.ListChangeListener;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;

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
    private TextField txtBuscarProducto;
    @FXML
    private TableView<Producto> tablaProductosBuscados;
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
    @FXML
    AnchorPane vistaNuevaVenta;
    @FXML
    private TextField txtCedulaCliente;
    @FXML
    private TextField txtCedulaReferido;
    @FXML
    private TextField txtNombreClienteReferido;
    @FXML
    private Button btnCrearNuevaVenta;
    @FXML
    private TextField txtBuscarCliente;
    @FXML
    private TableColumn<Cliente, String> columnaNombre;
    @FXML
    private TableColumn<Cliente, String> columnaCedula;
    @FXML
    private TableColumn<Cliente, Float> columnaPuntos;
    @FXML
    private TableView<Cliente> tablaClientesBuscados;
    @FXML
    private TextField txtNombreCliente1;
    @FXML
    private Label labelIva;
    @FXML
    private Label labelTotal;
    @FXML
    private CheckBox checkIva;
    
    private ObservableList<Producto> productosFactura;
    private Producto p;
    private Cliente c;
    private Cliente cReferido = null;

    private Usuario usuario;
    
    public void setUsuario(Usuario usuario){
        this.usuario = usuario;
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
                    Alert alert = new Alert(Alert.AlertType.INFORMATION);
                    alert.setTitle("Información");
                    alert.setHeaderText(null);
                    alert.setContentText("Este producto no tiene unidades disponibles");
                    alert.showAndWait();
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
    
    private void limpiarFormularioCliente(){
        txtNombreCliente.setText("");
        txtCedulaCliente.setText("");
        txtNombreClienteReferido.setText("");
        txtCedulaReferido.setText("");
        // Limpiar tabla de busqueda cliente
        txtBuscarCliente.setText("");
        tablaClientesBuscados.setItems(FXCollections.observableArrayList());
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
                    Alert alert = new Alert(Alert.AlertType.INFORMATION);
                    alert.setTitle("Información");
                    alert.setHeaderText(null);
                    
                    if(txtCantidadExistente.getText().equals("0")){
                        alert.setContentText("No hay más unidades disponibles");
                        alert.showAndWait();
                    }else{
                        alert.setContentText("Cantidad mayor a la existente");
                        alert.showAndWait();
                    }
                }
            }else{
                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Información");
                alert.setHeaderText(null);
                alert.setContentText("La cantidad tiene que ser mayor a 0");
                alert.showAndWait();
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
    
    // Genera y muestra total, iva y total a pagar
    private void totalPagar() {
        float totalPagar, iva=0, total = 0;
        for(Producto pro: productosFactura){
            total += pro.getPrecioTotal();
        }
        if(checkIva.isSelected())
            iva = (float) (total * 0.19);
        
        totalPagar = iva + total;
        
        labelTotal.setText(String.format("%,.2f", total));
        labelIva.setText(String.format("%,.2f", iva));
        labelTotalPagar.setText(String.format("%,.2f", totalPagar));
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
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Información");
            alert.setHeaderText(null);
            alert.setContentText("Seleccione un producto");
            alert.showAndWait();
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
        }
    }
    
    private void inicializarTablas() {
        // Tabla Busqueda de Clientes
        columnaNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        columnaCedula.setCellValueFactory(new PropertyValueFactory<>("cedula"));
        columnaPuntos.setCellValueFactory(new PropertyValueFactory<>("puntos"));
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
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Información");
        alert.setHeaderText(null);
        
        if(productosFactura.size() == 0) {
            alert.setContentText("No hay productos agregados");
            alert.showAndWait();
            return;
        }
        Float totalCancelado = null;
        if(txtTotalCancelado.getText().equals("")){
                alert.setContentText("El campo (total cancelado) no puede ir vacío");
            alert.showAndWait();
            return;
        }else{
            
            totalCancelado = Float.valueOf(txtTotalCancelado.getText());
            Float totalPagar = Float.valueOf(convertirFloat(labelTotalPagar.getText()));
            
            if(totalCancelado < totalPagar){
                alert.setContentText("El total a cancelar no puede ser menor al total a pagar");
                alert.showAndWait();
                return;
            }else {                
                alert.setContentText("El devuelto es: "+String.format("%,.2f",(totalCancelado - totalPagar)));
                alert.showAndWait();
            }
        }
        
        vistaNuevaVenta.setVisible(false);
        
        registrarVenta();
        registrarDetalle();
        actualizarCantidad();
        limpiarTablaFactura();
        limpiarTodosLosCampos();
    }
    private void registrarVenta() {
        VentaDAO vDao = new VentaDAO();
        Venta v = new Venta();
        
        java.util.Date d = new java.util.Date();
        java.sql.Date fecha = new java.sql.Date(d.getTime());        
        
        v.setId_cliente(c.getId());
        v.setId_vendedor(usuario.getId());
        v.setTotal(convertirFloat(labelTotal.getText()));
        v.setFecha(fecha);
        v.setImpuestos(convertirFloat(labelIva.getText()));
        vDao.setContadorFactura();
        v.setNumero(vDao.getContadorFactura());
        vDao.registrarVenta(v);
        
        añadirPuntosReferido((v.getTotal() + v.getImpuestos()));
    }

    private void registrarDetalle() {
        VentaDAO vDao = new VentaDAO();
        int numeroFactura = vDao.getContadorFactura();
        int id = vDao.idUltimaVenta();
        Detalle detalleVenta = new Detalle();
        for (Producto pro: productosFactura) {
            detalleVenta.setId_producto(pro.getId());
            detalleVenta.setCantidad(pro.getCantidad());
            detalleVenta.setPrecioTotal(pro.getPrecioTotal());
            detalleVenta.setId_venta(id);
            vDao.registrarDetalle(detalleVenta);
        }
        
        String vendedor = usuario.getNombre();
        
        Float iva = convertirFloat(labelIva.getText());
        Float total = convertirFloat(labelTotal.getText());
        
        java.util.Date d = new java.util.Date();
        java.sql.Date fecha = new java.sql.Date(d.getTime());

        vDao.imprimir(c, vendedor, fecha+"", fecha+"",numeroFactura, productosFactura, iva, total);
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
    
    private void añadirPuntosReferido(float total) {
        if(cReferido == null)
            return;
        
        float puntosReferido = cReferido.getPuntos();
        if(total >= 180000 && total <= 300000)
            cReferido.setPuntos((float) (puntosReferido + (total*0.01)));
        else if(total > 300000 && total <= 700000)
            cReferido.setPuntos((float) (puntosReferido + (total*0.015)));
        else if(total > 700000)
            cReferido.setPuntos((float) (puntosReferido + (total*0.02)));
        else
            return;
        
        ClienteDAO cliente = new ClienteDAO();
        cliente.modificar(cReferido);
    }
    
    private void limpiarTablaFactura(){
        productosFactura.clear();
    }
    
    private void limpiarTodosLosCampos(){
        limpiarFormulario();
        limpiarFormularioCliente();
        txtReferencia.setText("");
        txtNombreCliente1.setText("");
        txtTotalCancelado.setText("");
        labelTotalPagar.setText("0");
        labelIva.setText("0");
        labelTotal.setText("0");
        
    }
    
    // Vista nueva venta cliente
    
    @FXML
    private void buscarCedulaClienteEnter(KeyEvent event) {
        if(event.getCode() == KeyCode.ENTER)
            buscarClienteCedula();
    }

    @FXML
    private void buscarCedulaReferidoEnter(KeyEvent event) {
        if(event.getCode() == KeyCode.ENTER)
            buscarClienteReferidoCedula();
    }

    @FXML
    private void buscarCedulaCliente(MouseEvent event) {
        buscarClienteCedula();
    }

    @FXML
    private void buscarCedulaReferido(MouseEvent event) {
        buscarClienteReferidoCedula();
    }

    @FXML
    private void buscarClienteEnter(KeyEvent event) {
        if(event.getCode() == KeyCode.ENTER)
            buscarClienteNombre();
    }

    @FXML
    private void buscarCliente(MouseEvent event) {
        buscarClienteNombre();
    }
    

    @FXML
    private void actionEvent(ActionEvent event) {
        Object evt = event.getSource();
        if(evt.equals(btnCrearNuevaVenta)){
            if(txtNombreCliente.getText().equals("")){
                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Información");
                alert.setHeaderText(null);
                alert.setContentText("Por favor, ingrese un cliente");
                alert.showAndWait();
                return;
            }
            
            
            if(!(txtNombreClienteReferido.getText().equals(""))){
                
                if(c.getCedula().equals(cReferido.getCedula())){
                    Alert alert = new Alert(Alert.AlertType.INFORMATION);
                    alert.setTitle("Información");
                    alert.setHeaderText(null);
                    alert.setContentText("El referido no puede ser el mismo cliente");
                    alert.showAndWait();
                    // Limpiar campo de referido y objeto.
                    txtCedulaReferido.setText("");
                    txtNombreClienteReferido.setText("");
                    cReferido = null;
                    
                    return;
                }
                
                Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
                alert.setTitle("Confirmación");
                alert.setHeaderText(null);
                alert.setContentText("¿Este es un trabajo completo?");

                ButtonType botonSi = new ButtonType("Sí");
                ButtonType botonNo = new ButtonType("No");
                alert.getButtonTypes().setAll(botonSi, botonNo);

                Optional<ButtonType> result = alert.showAndWait();
                if (result.get() != botonSi){
                    // El usuario presionó el botón no o cerró la alerta
                    cReferido = null;
                }
            }
            // Mostramos la vista para crear la nueva venta
            
            vistaNuevaVenta.setVisible(true);
            
        }
    }
    private void buscarClienteNombre(){
        String nombre = txtBuscarCliente.getText();
        if(!nombre.equals("")){
            ObservableList<Cliente> clientes = FXCollections.observableArrayList(new ClienteDAO().buscarNombre(txtBuscarCliente.getText()));
            tablaClientesBuscados.setItems(clientes);
        }
    }
    
    private void buscarClienteCedula() {
        String cedula = txtCedulaCliente.getText();
        if(!cedula.equals("")){
            c = new ClienteDAO().buscar(cedula);
            if(c == null)
                return;
            txtNombreCliente.setText(c.getNombre());
            txtNombreCliente1.setText(c.getNombre());

        }
    }
    
    private void buscarClienteReferidoCedula() {
        String cedula = txtCedulaReferido.getText();
        if(!cedula.equals("")){
            cReferido = new ClienteDAO().buscar(cedula);
            if(cReferido == null)
                return;
            txtNombreClienteReferido.setText(cReferido.getNombre());
        }
    }

    @FXML
    private void onCheckIva() {
        totalPagar();
    }

    @FXML
    private void onAtrasNuevaVenta() {
        limpiarTablaFactura();
        limpiarTodosLosCampos();
        vistaNuevaVenta.setVisible(false);
    }

    public float convertirFloat(String numeroString){
        float numero;
        numeroString = numeroString.replace(".", "");
        numeroString = numeroString.replace(",", ".");
        
        numero = Float.parseFloat(numeroString);
        
        return numero;
    }
    
}
