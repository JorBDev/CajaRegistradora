/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package Controlador;

import Modelo.Cliente;
import Modelo.ClienteDAO;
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
public class ClientesController implements Initializable {

    @FXML
    private TableView<Cliente> tablaClientes;
    @FXML
    private TableColumn<Cliente, String> columnaNombre;
    @FXML
    private TableColumn<Cliente, String> columnaTelefono;
    @FXML
    private Button btnBuscarCliente;
    @FXML
    private Button btnAgregarCliente;
    @FXML
    private AnchorPane contenedorModificar;
    @FXML
    private TextField txtBuscar;
    @FXML
    private TextField txtNombre;
    @FXML
    private Button btnEliminar;
    @FXML
    private Button btnActualizar;
    @FXML
    private AnchorPane contenedorAgregar;
    @FXML
    private TextField txtNombreAgg;
    @FXML
    private Button btnAgregar;
    @FXML
    private TableColumn<Cliente, String> columnaCedula;
    @FXML
    private TableColumn<Cliente, Float> columnaPuntos;
    @FXML
    private TableColumn<Cliente, String> columnaCorreo;
    @FXML
    private TextField txtCedula;
    @FXML
    private TextField txtPuntos;
    @FXML
    private TextField txtCedulaAgg;
    @FXML
    private TextField txtCiudad;
    @FXML
    private TextField txtBarrio;
    @FXML
    private TextField txtTelefono;
    @FXML
    private TextField txtTelefonoAgg;
    @FXML
    private TextField txtCiudadAgg;
    @FXML
    private TextField txtBarrioAgg;
    @FXML
    private TextField txtCorreo;
    @FXML
    private TextField txtCorreoAgg;
    
    
    ObservableList<Cliente> clientes;
    private int posicionClienteEnTabla;
    

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // Inicializamos la tabla
        this.inicializarTablaClientes();
        
        // Seleccionar las tuplas de la tabla de las personas
        final ObservableList<Cliente> tablaPersonaSel = tablaClientes.getSelectionModel().getSelectedItems();
        tablaPersonaSel.addListener(selectorTablaClientes);
    }    
    private void inicializarTablaClientes() {
        columnaNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        columnaCedula.setCellValueFactory(new PropertyValueFactory<>("cedula"));
        columnaCorreo.setCellValueFactory(new PropertyValueFactory<>("correo"));
        columnaTelefono.setCellValueFactory(new PropertyValueFactory<>("telefono"));        
        columnaPuntos.setCellValueFactory(new PropertyValueFactory<>("puntos"));
        
        clientes = FXCollections.observableArrayList(new ClienteDAO().ListarClientes());
        tablaClientes.setItems(clientes);
    }
    
    /**
     * Listener de la tabla personas
     */
    private final ListChangeListener<Cliente> selectorTablaClientes =
            (ListChangeListener.Change<? extends Cliente> c) -> {
                limpiarFormulario();
                contenedorModificar.setVisible(true);
                contenedorAgregar.setVisible(false);
                ponerClienteSeleccionado();
            };
    
    /**
     * PARA SELECCIONAR UNA CELDA DE LA TABLA "tablaPersonas"
     * @return 
     */
    public Cliente getTablaProductoSeleccionado() {
        if (tablaClientes != null) {
            List<Cliente> tabla = tablaClientes.getSelectionModel().getSelectedItems();
            if (tabla.size() == 1) {
                final Cliente competicionSeleccionada = tabla.get(0);
                return competicionSeleccionada;
            }
        }
        return null;
    }
    
     /**
     * Método para poner en los textFields la tupla que selccionemos
     */
    private void ponerClienteSeleccionado() {
        final Cliente cliente = getTablaProductoSeleccionado();
        posicionClienteEnTabla = clientes.indexOf(cliente); // Guardamos indice del producto
        ponerDatosTextFields(cliente);
    }
    
    private void ponerClienteBuscado(String cedula) {
        ClienteDAO consulta = new ClienteDAO();
        final Cliente cliente = consulta.buscar(cedula);
        if(cliente != null) {
            for (int i = 0; i < clientes.size(); i++){
                Cliente c = clientes.get(i);
                if (c.getCedula().equals(cedula)){
                    posicionClienteEnTabla = i;
                    break;
                }
            }
        }
        ponerDatosTextFields(cliente);
    }
    
    private void ponerDatosTextFields(Cliente cliente) {
        if (cliente != null) {
            // Pongo los textFields con los datos correspondientes
            txtNombre.setText(cliente.getNombre());
            txtCedula.setText(cliente.getCedula());
            txtCorreo.setText(cliente.getCorreo());
            txtPuntos.setText(cliente.getPuntos()+"");
            txtTelefono.setText(cliente.getTelefono());
            txtCiudad.setText(cliente.getCiudad());
            txtBarrio.setText(cliente.getBarrio());
        }else {
            limpiarFormulario();
        }
    }
    
    private void limpiarFormulario() {
        txtBuscar.setText("");
        txtNombre.setText("");
        txtCedula.setText("");
        txtPuntos.setText("");
        txtTelefono.setText("");
        txtCiudad.setText("");
        txtBarrio.setText("");
        txtCorreo.setText("");
        
        txtNombreAgg.setText("");
        txtCedulaAgg.setText("");
        txtTelefonoAgg.setText("");
        txtCiudadAgg.setText("");
        txtBarrioAgg.setText("");
        txtCorreoAgg.setText("");
    }

    @FXML
    private void actionEvent(ActionEvent event) {
        Object evt = event.getSource();
        if(evt.equals(btnBuscarCliente)){
            contenedorModificar.setVisible(true);
        }else if(evt.equals(btnAgregarCliente)){
            contenedorAgregar.setVisible(true);
        }
    }
    
    @FXML
    private void buscar(MouseEvent event) {
        String cedula = txtBuscar.getText();
        if(cedula.length() > 0) {
            ponerClienteBuscado(cedula);
        }
    }

    @FXML
    private void buscarEnter(KeyEvent event) {
        if(event.getCode() == KeyCode.ENTER){
            String cedula = txtBuscar.getText();
            if(cedula.length() > 0) {
                ponerClienteBuscado(cedula);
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
        ClienteDAO consulta = new ClienteDAO();
        
        if(evt.equals(btnAgregar)){
            if(txtNombreAgg.getText().isEmpty() || txtCedulaAgg.getText().isEmpty() 
                    || txtTelefonoAgg.getText().isEmpty() || txtCorreoAgg.getText().isEmpty()){
                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Información");
                alert.setHeaderText(null);
                alert.setContentText("No puede haber ninguno de los 4 primeros campos vacíos");
                alert.showAndWait();
                return;
            }
            
            Cliente cliente = new Cliente();
            cliente.setNombre(txtNombreAgg.getText());
            cliente.setCedula(txtCedulaAgg.getText());
            cliente.setTelefono(txtTelefonoAgg.getText());
            cliente.setCiudad(txtCiudadAgg.getText());
            cliente.setBarrio(txtBarrioAgg.getText());
            cliente.setCorreo(txtCorreoAgg.getText());
            
            if(consulta.registrar(cliente)){
                clientes.add(cliente);
                limpiarFormulario();
            }
            
        }else{
            if(txtNombre.getText().isEmpty() || txtCedula.getText().isEmpty() || txtPuntos.getText().isEmpty()
                    || txtTelefono.getText().isEmpty() || txtCorreo.getText().isEmpty()){
                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Información");
                alert.setHeaderText(null);
                alert.setContentText("No puede haber ningun de los primeros 5 campos vacíos");
                alert.showAndWait();
                return;
            }
            if(posicionClienteEnTabla == -1)return;
            Cliente cliente = new Cliente();
            cliente.setId(clientes.get(posicionClienteEnTabla).getId());
            cliente.setNombre(txtNombre.getText());
            cliente.setCedula(txtCedula.getText());
            cliente.setPuntos(Float.parseFloat(txtPuntos.getText()));
            cliente.setTelefono(txtTelefono.getText());
            cliente.setCiudad(txtCiudad.getText());
            cliente.setBarrio(txtBarrio.getText());
            cliente.setCorreo(txtCorreo.getText());
        
            if(evt.equals(btnActualizar)){
                if(consulta.modificar(cliente)){
                    clientes.set(posicionClienteEnTabla, cliente);
                    limpiarFormulario();
                }
                
            }else if(evt.equals(btnEliminar)){
                if(consulta.eliminar(cliente)){
                    clientes.remove(posicionClienteEnTabla);
                    limpiarFormulario();
                }
            }
        }
    }

    
    
}
