/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package Controlador;

import Modelo.Cliente;
import Modelo.ClienteDAO;
import Modelo.Premio;
import Modelo.PremioDAO;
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
public class PremiosController implements Initializable {

    @FXML
    private TableView<Premio> tablaPremios;
    @FXML
    private TableColumn<Premio, String> columnaPremio;
    @FXML
    private TableColumn<Premio, Float> columnaPrecio;
    @FXML
    private AnchorPane contenedorModificar;
    @FXML
    private TextField txtCedula;
    @FXML
    private TextField txtNombre;
    @FXML
    private Button btnBuscarProducto;
    @FXML
    private TextField txtPuntos;
    @FXML
    private Button btnReclamarPremio;
    @FXML
    private Button btnEliminar;
    @FXML
    private Button btnActualizar;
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
    private TextField txtPremioReclamar;
    
    private ObservableList<Premio> premios;
    private int posicionPremioEnTabla = -1;
    private Cliente c = null;
    
    
    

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
                btnBuscarProducto.setDisable(false);
                ponerPremioSeleccionado();
                onToggleBtnReclamar();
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
        posicionPremioEnTabla = premios.indexOf(premio); // Guardamos indice del producto
        ponerDatosTextFields(premio);
    }
    
    private void limpiarFormulario() {
        txtPremioAgg.setText("");
        txtPrecioAgg.setText("");
    }
    
    private void limpiarFormularioInicio() {
        txtCedula.setText("");
        txtNombre.setText("");
        txtPuntos.setText("");
        
        txtPremioReclamar.setText("");
        btnReclamarPremio.setDisable(true);
    }
    
    private void ponerDatosTextFields(Premio premio) {
        if (premio != null) {
            txtPremio.setText(premio.getPremio());
            txtPrecio.setText(premio.getPrecio()+"");
            txtPremioReclamar.setText(premio.getPremio());
        }
    }
    
    @FXML
    private void actionEvent(ActionEvent event) {
        Object evt = event.getSource();
        if(evt.equals(btnAgregarPremio))
            contenedorAgregar.setVisible(true);
        else if(evt.equals(btnBuscarProducto))
            contenedorModificar.setVisible(true);
        
    }

    @FXML
    private void actionEventCRUD(ActionEvent event) {
        Object evt = event.getSource();
        PremioDAO consulta = new PremioDAO();
        
        if(evt.equals(btnAgregar)){
            if(txtPremioAgg.getText().isEmpty() || txtPrecioAgg.getText().isEmpty()){
                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Información");
                alert.setHeaderText(null);
                alert.setContentText("No puede haber ningun campo vacío");
                alert.showAndWait();
                return;
            }
            
            Premio premio = new Premio();
            premio.setPremio(txtPremioAgg.getText());
            premio.setPrecio(Float.parseFloat(txtPrecioAgg.getText()));
            
            if(consulta.registrar(premio)){
                tablaPremios.getSelectionModel().clearSelection();
                premios.add(premio);
                limpiarFormulario();
            }
        }else{
            if(txtPremio.getText().isEmpty() || txtPrecio.getText().isEmpty()){
                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Información");
                alert.setHeaderText(null);
                alert.setContentText("No puede haber ningun campo vacío");
                alert.showAndWait();
                return;
            }
            if(posicionPremioEnTabla == -1)return;
            Premio premio = new Premio();
            premio.setId(premios.get(posicionPremioEnTabla).getId());
            premio.setPremio(txtPremio.getText());
            premio.setPrecio(Float.parseFloat(txtPrecio.getText()));
        
            if(evt.equals(btnActualizar)){
                if(consulta.modificar(premio)){
                    premios.set(posicionPremioEnTabla, premio);
                    tablaPremios.getSelectionModel().clearSelection();
                }
            }else if(evt.equals(btnEliminar)){
                if(consulta.eliminar(premio)){
                    
                    premios.remove(posicionPremioEnTabla);
                    tablaPremios.getSelectionModel().clearSelection();
                }
            }
            
            contenedorModificar.setVisible(false);
            btnBuscarProducto.setDisable(true);
            txtPremioReclamar.setText("");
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
        
        btnBuscarProducto.setDisable(true);
        txtPremioReclamar.setText("");
        limpiarFormulario();
    }
    
    @FXML
    private void buscarCedulaEnter(KeyEvent event) {
        if(event.getCode() == KeyCode.ENTER)
            buscarClienteCedula();
    }

    @FXML
    private void buscarCedula(MouseEvent event) {
        buscarClienteCedula();
    }
    
    private void buscarClienteCedula() {
        String cedula = txtCedula.getText();
        if(!cedula.equals("")){
            c = new ClienteDAO().buscar(cedula);
            if(c == null)
                return;
            txtNombre.setText(c.getNombre());
            txtPuntos.setText(c.getPuntos()+"");
            
            if(!(btnBuscarProducto.isDisable()))    
                onToggleBtnReclamar();
        }
    }
    
    private void onToggleBtnReclamar() {
        if(c == null)
            return;
        
        if(posicionPremioEnTabla == -1)
            return;
        
        float puntosPremio = premios.get(posicionPremioEnTabla).getPrecio();
        
        if(c.getPuntos() >= puntosPremio)
            btnReclamarPremio.setDisable(false);
        else
            btnReclamarPremio.setDisable(true);
    }

    @FXML
    private void onReclamarPremio(ActionEvent event) {
        ClienteDAO cliente = new ClienteDAO();
        float puntosPremio = premios.get(posicionPremioEnTabla).getPrecio();
        c.setPuntos(c.getPuntos()-puntosPremio);
        cliente.modificarPuntos(c);
        
        limpiarFormularioInicio();
        tablaPremios.getSelectionModel().clearSelection();
        btnBuscarProducto.setDisable(true);
        
    }
    
    

    
    
}
