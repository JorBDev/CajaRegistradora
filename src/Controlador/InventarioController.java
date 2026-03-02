/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package Controlador;

import Modelo.Producto;
import Modelo.ProductoDAO;
import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.collections.ListChangeListener;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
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
public class InventarioController implements Initializable {

    @FXML
    private TableView<Producto> tablaProductos;
    @FXML
    private TableColumn<Producto, String> columnaNombre;
    @FXML
    private TableColumn<Producto, String> columnaReferencia;
    @FXML
    private TableColumn<Producto, Float> columnaPrecio;
    @FXML
    private TableColumn<Producto, Integer> columnaCantidad;
    @FXML
    private TextField txtNombre;
    @FXML
    private TextField txtReferencia;
    @FXML
    private TextField txtPrecio;
    @FXML
    private TextField txtCantidad;
    @FXML
    private Button btnBuscarProducto;
    @FXML
    private Button btnAgregarProducto;
    @FXML
    private AnchorPane contenedorModificar;
    @FXML
    private TextField txtBuscar;
    @FXML
    private AnchorPane contenedorAgregar;
    @FXML
    private Button btnAgregar;
    @FXML
    private Button btnEliminar;
    @FXML
    private Button btnActualizar;
    @FXML
    private TextField txtNombreAgg;
    @FXML
    private TextField txtReferenciaAgg;
    @FXML
    private TextField txtPrecioAgg;
    @FXML
    private TextField txtCantidadAgg;
    
    ObservableList<Producto> productos;
    private int posicionProductoEnTabla;
    
    
    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // Inicializamos la tabla
        this.inicializarTablaProductos();
        
        // Seleccionar las tuplas de la tabla de las personas
        final ObservableList<Producto> tablaPersonaSel = tablaProductos.getSelectionModel().getSelectedItems();
        tablaPersonaSel.addListener(selectorTablaProductos);
        
    }
    
    private void inicializarTablaProductos() {
        columnaNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        columnaReferencia.setCellValueFactory(new PropertyValueFactory<>("referencia"));
        columnaPrecio.setCellValueFactory(new PropertyValueFactory<>("precio"));
        columnaCantidad.setCellValueFactory(new PropertyValueFactory<>("cantidad"));
        
        productos = FXCollections.observableArrayList(new ProductoDAO().ListarProductos());
        tablaProductos.setItems(productos);
    }
    
    /**
     * Listener de la tabla personas
     */
    private final ListChangeListener<Producto> selectorTablaProductos =
            (ListChangeListener.Change<? extends Producto> c) -> {
                limpiarFormulario();
                contenedorModificar.setVisible(true);
                contenedorAgregar.setVisible(false);
                ponerProductoSeleccionado();
            };
    
    /**
     * PARA SELECCIONAR UNA CELDA DE LA TABLA "tablaPersonas"
     * @return 
     */
    public Producto getTablaProductoSeleccionado() {
        if (tablaProductos != null) {
            List<Producto> tabla = tablaProductos.getSelectionModel().getSelectedItems();
            if (tabla.size() == 1) {
                final Producto competicionSeleccionada = tabla.get(0);
                return competicionSeleccionada;
            }
        }
        return null;
    }
    
     /**
     * Método para poner en los textFields la tupla que selccionemos
     */
    private void ponerProductoSeleccionado() {
        final Producto producto = getTablaProductoSeleccionado();
        posicionProductoEnTabla = productos.indexOf(producto); // Guardamos indice del producto
        ponerDatosTextFields(producto);
    }
    
    private void ponerProductoBuscado(String referencia) {
        ProductoDAO consulta = new ProductoDAO();
        final Producto producto = consulta.buscar(referencia);
        if(producto != null) {
            for (int i = 0; i < productos.size(); i++){
                Producto p = productos.get(i);
                if (p.getReferencia().equals(referencia)){
                    posicionProductoEnTabla = i;
                    break;
                }
            }
        }
        ponerDatosTextFields(producto);
    }
    
    private void ponerDatosTextFields(Producto producto) {
        if (producto != null) {
            // Pongo los textFields con los datos correspondientes
            txtNombre.setText(producto.getNombre());
            txtReferencia.setText(producto.getReferencia());
            txtCantidad.setText(producto.getCantidad()+"");
            txtPrecio.setText(producto.getPrecio()+"");
        }else {
            limpiarFormulario();
        }
    }
    
    private void limpiarFormulario() {
        txtBuscar.setText("");
        txtNombre.setText("");
        txtReferencia.setText("");
        txtCantidad.setText("");
        txtPrecio.setText("");
        
        txtNombreAgg.setText("");
        txtReferenciaAgg.setText("");
        txtCantidadAgg.setText("");
        txtPrecioAgg.setText("");
    }

    @FXML
    private void actionEvent(ActionEvent event) {
        Object evt = event.getSource();
        if(evt.equals(btnBuscarProducto)){
            contenedorModificar.setVisible(true);
        }else if(evt.equals(btnAgregarProducto)){
            contenedorAgregar.setVisible(true);
        }
    }


    @FXML
    private void buscar(MouseEvent event) {
        String referencia = txtBuscar.getText();
        if(referencia.length() > 0) {
            ponerProductoBuscado(referencia);
        }
    }

    @FXML
    private void buscarEnter(KeyEvent event) {
        if(event.getCode() == KeyCode.ENTER){
            String referencia = txtBuscar.getText();
            if(referencia.length() > 0) {
                ponerProductoBuscado(referencia);
            }
        }
    }

    @FXML
    private void regresar(MouseEvent event) {
        contenedorModificar.setVisible(false);
        limpiarFormulario();
    }

    @FXML
    private void regresarAdd(MouseEvent event) {
        contenedorAgregar.setVisible(false);
        limpiarFormulario();
    }

    @FXML
    private void actionEventCRUD(ActionEvent event) {
        Object evt = event.getSource();
        ProductoDAO consulta = new ProductoDAO();
        
        if(evt.equals(btnAgregar)){
            if(txtNombreAgg.getText().isEmpty() || txtReferenciaAgg.getText().isEmpty() || 
                txtPrecioAgg.getText().isEmpty() || txtCantidadAgg.getText().isEmpty()){
                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Información");
                alert.setHeaderText(null);
                alert.setContentText("No puede haber ningun campo vacío");
                alert.showAndWait();
                return;
            }
            
            Producto producto = new Producto();
            producto.setNombre(txtNombreAgg.getText());
            producto.setReferencia(txtReferenciaAgg.getText());
            producto.setPrecio(Float.parseFloat(txtPrecioAgg.getText()));
            producto.setCantidad(Integer.parseInt(txtCantidadAgg.getText()));
            
            if(consulta.registrar(producto)){
                productos.add(producto);
                limpiarFormulario();
            }
            
        }else{
            if(txtNombre.getText().isEmpty() || txtReferencia.getText().isEmpty() || 
                    txtPrecio.getText().isEmpty() || txtCantidad.getText().isEmpty()){
                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Información");
                alert.setHeaderText(null);
                alert.setContentText("No puede haber ningun campo vacío");
                alert.showAndWait();
                return;
            }
            if(posicionProductoEnTabla == -1)return;
            Producto producto = new Producto();
            producto.setId(productos.get(posicionProductoEnTabla).getId());
            producto.setNombre(txtNombre.getText());
            producto.setReferencia(txtReferencia.getText());
            producto.setPrecio(Float.parseFloat(txtPrecio.getText()));
            producto.setCantidad(Integer.parseInt(txtCantidad.getText()));
        
            if(evt.equals(btnActualizar)){
                if(consulta.modificar(producto)){
                    productos.set(posicionProductoEnTabla, producto);
                    limpiarFormulario();
                }
                
            }else if(evt.equals(btnEliminar)){
                if(consulta.eliminar(producto)){
                    productos.remove(posicionProductoEnTabla);
                    limpiarFormulario();
                }
            }
        }
    }

    @FXML
    private void onExportarInventario(MouseEvent event) {
        ProductoDAO exportar = new ProductoDAO();
        exportar.ExportarProductos();
    }

    
}
