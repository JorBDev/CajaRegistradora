/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package Controlador;

import Modelo.Premio;
import Modelo.PremioDAO;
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
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javax.swing.JOptionPane;

/**
 * FXML Controller class
 *
 * @author jorge
 */
public class PremiosController implements Initializable {

    @FXML
    private AnchorPane vistaPremios;
    @FXML
    private TableView<Premio> tablaPremios;
    @FXML
    private TableColumn<Premio, String> columnaPremio;
    @FXML
    private TableColumn<Premio, Float> columnaPrecio;
    @FXML
    private AnchorPane contenedorModificar;
    @FXML
    private Button btnEliminar;
    @FXML
    private Button btnActualizar;
    @FXML
    private ImageView btnRegresar;
    @FXML
    private Button btnAgregarPremio;
    @FXML
    private TextField txtPremio;
    @FXML
    private TextField txtPrecio;
    @FXML
    private AnchorPane contenedorAgregar;
    @FXML
    private TextField txtPremioAgg;
    @FXML
    private TextField txtPrecioAgg;
    @FXML
    private Button btnAgregar;
    @FXML
    private ImageView btnRegresarAgg;
    
    private ObservableList<Premio> premios;
    private int posicionProductoEnTabla;
    

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        inicializarTabla();
        
        // Seleccionar las tuplas de la tabla de las personas
        final ObservableList<Premio> tablaPremioSel = tablaPremios.getSelectionModel().getSelectedItems();
        tablaPremioSel.addListener(selectorTablaPremios);
    }    

    
    private void inicializarTabla() {
        // Tabla Ventas
        columnaPremio.setCellValueFactory(new PropertyValueFactory<>("premio"));
        columnaPrecio.setCellValueFactory(new PropertyValueFactory<>("precio"));
        
        premios = FXCollections.observableArrayList(new PremioDAO().ListarPremios());
        tablaPremios.setItems(premios);
    }
    
    /**
     * Listener de la tabla personas
     */
    private final ListChangeListener<Premio> selectorTablaPremios =
            (ListChangeListener.Change<? extends Premio> c) -> {
                limpiarFormulario();
                contenedorModificar.setVisible(true);
                contenedorAgregar.setVisible(false);
                ponerPremioSeleccionado();
            };
    
    /**
     * PARA SELECCIONAR UNA CELDA DE LA TABLA "tablaPremios"
     * @return 
     */
    public Premio getTablaProductoSeleccionado() {
        if (tablaPremios != null) {
            List<Premio> tabla = tablaPremios.getSelectionModel().getSelectedItems();
            if (tabla.size() == 1) {
                final Premio competicionSeleccionada = tabla.get(0);
                return competicionSeleccionada;
            }
        }
        return null;
    }
    
     /**
     * Método para poner en los textFields la tupla que selccionemos
     */
    private void ponerPremioSeleccionado() {
        final Premio premio = getTablaProductoSeleccionado();
        posicionProductoEnTabla = premios.indexOf(premio); // Guardamos indice del producto
        ponerDatosTextFields(premio);
    }
    
    private void limpiarFormulario() {
        txtPremio.setText("");
        txtPrecio.setText("");
        
        txtPremioAgg.setText("");
        txtPrecioAgg.setText("");
    }
    
    private void ponerDatosTextFields(Premio premio) {
        if (premio != null) {
            txtPremio.setText(premio.getPremio());
            txtPrecio.setText(premio.getPrecio()+"");
        }else {
            limpiarFormulario();
        }
    }
    
    @FXML
    private void actionEvent(ActionEvent event) {
        Object evt = event.getSource();
        if(evt.equals(btnAgregarPremio))
            contenedorAgregar.setVisible(true);
        
    }

    @FXML
    private void actionEventCRUD(ActionEvent event) {
        Object evt = event.getSource();
        PremioDAO consulta = new PremioDAO();
        
        if(evt.equals(btnAgregar)){
            if(txtPremioAgg.getText().isEmpty() || txtPrecioAgg.getText().isEmpty()){
                JOptionPane.showMessageDialog(null, "No puede haber ningun campo vacío");
                return;
            }
            
            Premio premio = new Premio();
            premio.setPremio(txtPremioAgg.getText());
            premio.setPrecio(Float.parseFloat(txtPrecioAgg.getText()));
            
            if(consulta.registrar(premio)){
                premios.add(premio);
            }
        }else{
            if(txtPremio.getText().isEmpty() || txtPrecio.getText().isEmpty()){
                JOptionPane.showMessageDialog(null, "No puede haber ningun campo vacío");
                return;
            }
            if(posicionProductoEnTabla == -1)return;
            Premio premio = new Premio();
            premio.setId(premios.get(posicionProductoEnTabla).getId());
            premio.setPremio(txtPremio.getText());
            premio.setPrecio(Float.parseFloat(txtPrecio.getText()));
        
            if(evt.equals(btnActualizar)){
                if(consulta.modificar(premio)){
                    premios.set(posicionProductoEnTabla, premio);
                }
            }else if(evt.equals(btnEliminar)){
                if(consulta.eliminar(premio)){
                    premios.remove(posicionProductoEnTabla);
                }
            }
        }
        
        limpiarFormulario();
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
    
}
