    /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package Controlador;

import Modelo.Detalle;
import Modelo.Usuario;
import Modelo.Venta;
import Modelo.VentaDAO;
import Modelo.VentasHoy;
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
    @FXML
    private TableView<VentasHoy> tablaVentas;
    @FXML
    private TableColumn<Venta, String> columnaCliente;
    @FXML
    private TableColumn<Venta, String> columnaVendedor;
    @FXML
    private TableColumn<Venta, Float> columnaTotal;
    @FXML
    private DatePicker fecha;
    @FXML
    private DatePicker fechaFin;
    @FXML
    private Label labelTotalDia;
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
    @FXML
    private TableColumn<Detalle, String> columnaCedula;
    @FXML
    private TableColumn<Venta, String> columnaNumero;
    @FXML
    private TableColumn<Venta, Date> columnaFecha;
    
    private ObservableList<VentasHoy> ventas;
    private ObservableList<Detalle> detallesVenta;
    
    Usuario usuario;
    void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }
    
    
    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        inicializarTabla();
        java.util.Date d = new java.util.Date();
        java.sql.Date date = new java.sql.Date(d.getTime());
        ventas = FXCollections.observableArrayList(new VentaDAO().listarVentas(date));
        tablaVentas.setItems(ventas);
        totalPagar();
        
        // Seleccionar las tuplas de la tabla de las personas
        final ObservableList<VentasHoy> tablaProductoSel = tablaVentas.getSelectionModel().getSelectedItems();
        tablaProductoSel.addListener(selectorTablaVentas);
    }
    
    private final ListChangeListener<VentasHoy> selectorTablaVentas =
            (ListChangeListener.Change<? extends VentasHoy> c) -> {
                ponerDetallesVentaSeleccionada();
            };

    private void ponerDetallesVentaSeleccionada() {
        VentasHoy v = getTablaVentaSeleccionado();
        if(v == null) return;
        detallesVenta = FXCollections.observableArrayList (new VentaDAO().listarDetallesVenta(v.getId()));
        tablaDetallesVenta.setItems(detallesVenta);
    }
    
    public VentasHoy getTablaVentaSeleccionado() {
        if (tablaVentas != null) {
            List<VentasHoy> tabla = tablaVentas.getSelectionModel().getSelectedItems();
            if (tabla.size() == 1) {
                final VentasHoy competicionSeleccionada = tabla.get(0);
                return competicionSeleccionada;
            }
        }
        return null;
    }
    
    private void inicializarTabla() {
        // Tabla Ventas
        columnaCedula.setCellValueFactory(new PropertyValueFactory<>("cedula"));
        columnaNumero.setCellValueFactory(new PropertyValueFactory<>("numeroFactura"));
        columnaCliente.setCellValueFactory(new PropertyValueFactory<>("cliente"));
        columnaVendedor.setCellValueFactory(new PropertyValueFactory<>("vendedor"));
        columnaTotal.setCellValueFactory(new PropertyValueFactory<>("total"));
        columnaFecha.setCellValueFactory(new PropertyValueFactory<>("fecha"));
        
        // Tabla Detalles Venta
        columnaProducto.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        columnaPrecio.setCellValueFactory(new PropertyValueFactory<>("precio"));
        columnaCantidad.setCellValueFactory(new PropertyValueFactory<>("cantidad"));
        columnaPrecioTotal.setCellValueFactory(new PropertyValueFactory<>("precioTotal"));
    }
    
    private void totalPagar() {
        float totalPagar = 0;
        for(VentasHoy v: ventas){
            totalPagar += v.getTotal();
        }
        labelTotalDia.setText(String.format("%,.2f", totalPagar));
    }

    @FXML
    private void fecha(ActionEvent event) {
        java.sql.Date date = Date.valueOf(fecha.getValue());
        ventas = FXCollections.observableArrayList(new VentaDAO().listarVentas(date));
        tablaVentas.setItems(ventas);
        fechaFin.setValue(null);
        totalPagar();
    }
    
    @FXML
    private void fechaFin(ActionEvent event) {
        if(fechaFin.getValue() == null)return;
        java.sql.Date date = Date.valueOf(fecha.getValue());
        java.sql.Date dateFin = Date.valueOf(fechaFin.getValue());
        ventas = FXCollections.observableArrayList(new VentaDAO().listarVentas(date,dateFin));
        tablaVentas.setItems(ventas);
        totalPagar();
    }
}
