/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package Controlador;

import Modelo.Detalle;
import Modelo.Producto;
import Modelo.Usuario;
import Modelo.Venta;
import Modelo.VentaDAO;
import java.net.URL;
import java.sql.Date;
import java.util.List;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.collections.ListChangeListener;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

/**
 * FXML Controller class
 *
 * @author jorge
 */
public class VentasHoyController implements Initializable {


    Usuario usuario;
    @FXML
    private TableView<Venta> tablaVentas;
    @FXML
    private TableColumn<Venta, String> columnaCliente;
    @FXML
    private TableColumn<Venta, String> columnaVendedor;
    @FXML
    private TableColumn<Venta, Float> columnaTotal;
    @FXML
    private DatePicker fecha;
    @FXML
    private Label labelTotalDia;
    
    private ObservableList<Venta> ventas;
    
    @FXML
    private TableView<Detalle> tablaDetallesVenta;
    @FXML
    private TableColumn<Detalle, String> columnaProducto;
    @FXML
    private TableColumn<Detalle, Float> columnaPrecio;
    @FXML
    private TableColumn<Detalle, Integer> columnaCantidad;
    @FXML
    private TableColumn<Detalle, Float> columnaPrecioTotal;
    
    private ObservableList<Detalle> detallesVenta;
    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        inicializarTabla();
        java.util.Date d = new java.util.Date();
        java.sql.Date date = new java.sql.Date(d.getTime());
        ventas = FXCollections.observableArrayList(new VentaDAO().listarventas(date));
        tablaVentas.setItems(ventas);
        totalPagar();
        
        // Seleccionar las tuplas de la tabla de las personas
        final ObservableList<Venta> tablaProductoSel = tablaVentas.getSelectionModel().getSelectedItems();
        tablaProductoSel.addListener(selectorTablaVentas);
    }

    void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }
    
    private final ListChangeListener<Venta> selectorTablaVentas =
            (ListChangeListener.Change<? extends Venta> c) -> {
                ponerDetallesVentaSeleccionada();
            };

    private void ponerDetallesVentaSeleccionada() {
        Venta v = getTablaVentaSeleccionado();
        if(v == null) return;
        detallesVenta = FXCollections.observableArrayList (new VentaDAO().listarDetallesVenta(v.getId()));
        tablaDetallesVenta.setItems(detallesVenta);
    }
    
    public Venta getTablaVentaSeleccionado() {
        if (tablaVentas != null) {
            List<Venta> tabla = tablaVentas.getSelectionModel().getSelectedItems();
            if (tabla.size() == 1) {
                final Venta competicionSeleccionada = tabla.get(0);
                return competicionSeleccionada;
            }
        }
        return null;
    }
    
    @FXML
    private void fecha(ActionEvent event) {
        java.sql.Date date = Date.valueOf(fecha.getValue());
        ventas = FXCollections.observableArrayList(new VentaDAO().listarventas(date));
        tablaVentas.setItems(ventas);
        totalPagar();
    }
    
    private void inicializarTabla() {
        // Tabla Ventas
        columnaCliente.setCellValueFactory(new PropertyValueFactory<>("cliente"));
        columnaVendedor.setCellValueFactory(new PropertyValueFactory<>("vendedor"));
        columnaTotal.setCellValueFactory(new PropertyValueFactory<>("total"));
        
        // Tabla Detalles Venta
        columnaProducto.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        columnaPrecio.setCellValueFactory(new PropertyValueFactory<>("precio"));
        columnaCantidad.setCellValueFactory(new PropertyValueFactory<>("cantidad"));
        columnaPrecioTotal.setCellValueFactory(new PropertyValueFactory<>("precioTotal"));
    }
    
    private void totalPagar() {
        float totalPagar = 0;
        for(Venta v: ventas){
            totalPagar += v.getTotal();
        }
        labelTotalDia.setText(""+totalPagar);
    }
}
