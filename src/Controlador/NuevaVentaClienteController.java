/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package Controlador;

import Modelo.Cliente;
import Modelo.ClienteDAO;
import Modelo.Producto;
import Modelo.Usuario;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import java.util.logging.Level;
import java.util.logging.Logger;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javax.swing.JOptionPane;

/**
 * FXML Controller class
 *
 * @author jorge
 */
public class NuevaVentaClienteController implements Initializable {

    @FXML
    private AnchorPane vistaNuevaVentaCliente;
    @FXML
    private TextField txtCedulaCliente;
    @FXML
    private TextField txtCedulaReferido;
    @FXML
    private ImageView btnBuscarCedulaCliente;
    @FXML
    private ImageView btnBuscarCedulaReferido;
    @FXML
    private TextField txtBuscarCliente;
    @FXML
    private ImageView btnBuscarCliente;
    @FXML
    private TableColumn<Cliente, String> columnaNombre;
    @FXML
    private TableColumn<Cliente, String> columnaCedula;
    @FXML
    private TableColumn<Cliente, Float> columnaPuntos;
    @FXML
    private TableView<Cliente> tablaClientesBuscados;
    @FXML
    private TextField txtNombreCliente;
    @FXML
    private TextField txtNombreClienteReferido;
    @FXML
    private Button btnCrearNuevaVenta;
    
    private AnchorPane vistaNuevaVenta;
    
    private Cliente c;
    private Usuario usuario;
    public void setUsuario(Usuario usuario){
        this.usuario = usuario;
    }

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
        System.out.println("Renderiza Nueva venta cliente");
        inicializarTablas();
        try {
            vistaNuevaVenta = loadFormNuevaVenta("NuevaVenta");
            vistaNuevaVentaCliente.getChildren().add(vistaNuevaVenta);
            vistaNuevaVenta.setVisible(false);
        } catch (IOException ex) {
            Logger.getLogger(MainController.class.getName()).log(Level.SEVERE, null, ex);
        }
        
    }    
    
    private AnchorPane loadFormNuevaVenta(String vista) throws IOException{
        
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/Vista/"+vista+".fxml"));
        AnchorPane anchorPane = (AnchorPane) loader.load();
        
        NuevaVentaController controlador = loader.getController();
        controlador.inicializarAtributos(usuario,vistaNuevaVenta);
        
        return anchorPane;
    }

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
    
    private void inicializarTablas() {
        // Tabla Busqueda de Clientes
        columnaNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        columnaCedula.setCellValueFactory(new PropertyValueFactory<>("cedula"));
        columnaPuntos.setCellValueFactory(new PropertyValueFactory<>("puntos"));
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
        }
    }
    
    private void buscarClienteReferidoCedula() {
        String cedula = txtCedulaReferido.getText();
        if(!cedula.equals("")){
            c = new ClienteDAO().buscar(cedula);
            if(c == null)
                return;
            txtNombreClienteReferido.setText(c.getNombre());
        }
    }

    @FXML
    private void actionEvent(ActionEvent event) {
        Object evt = event.getSource();
        if(evt.equals(btnCrearNuevaVenta)){
            if(txtNombreCliente.getText().equals("")){
                JOptionPane.showMessageDialog(null, "Por favor, ingrese un cliente");
                return;
            }
            // Mostramos la vista para crear la nueva venta
            
            vistaNuevaVenta.setVisible(true);
            
        }
    }
}
