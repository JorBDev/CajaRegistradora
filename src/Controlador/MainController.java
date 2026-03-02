/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package Controlador;

import Modelo.Usuario;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import java.util.logging.Level;
import java.util.logging.Logger;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

/**
 * FXML Controller class
 *
 * @author jorge
 */
public class MainController implements Initializable {

    @FXML
    private Label txtNombre;
    @FXML
    private Button btnCerrarSesion;
    @FXML
    private Button btnNuevaVenta;
    @FXML
    private Button btnInventario;
    @FXML
    private Button btnVentasHoy;
    @FXML
    private Button btnClientes;
    @FXML
    private Button btnPremios;
    @FXML
    private StackPane contenedor;
    
    private AnchorPane vistaNuevaVenta;
    
    private Usuario usuario;
    

    /**
     * Initializes the controller class.
     */
    void initAttributtes(Usuario usuario) {
        // paso 3
        this.txtNombre.setText(usuario.getNombre());
        this.usuario = usuario;
        
        try {
            vistaNuevaVenta = loadFormNuevaVenta("NuevaVenta", usuario );
            contenedor.getChildren().add(vistaNuevaVenta);
            vistaNuevaVenta.setVisible(true);
        } catch (IOException ex) {
            Logger.getLogger(MainController.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // paso 1
        
    }    
    
    //paso 2 interfaz
    private AnchorPane loadFormNuevaVenta(String vista, Usuario usuario) throws IOException{
        
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/Vista/"+vista+".fxml"));
        AnchorPane anchorPane = (AnchorPane) loader.load();
        
        NuevaVentaController controlador = loader.getController();
        controlador.setUsuario(usuario);
        
        return anchorPane;
    }
    
    private AnchorPane loadFormVentasHoy(String vista, Usuario usuario) throws IOException{
        
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/Vista/"+vista+".fxml"));
        AnchorPane anchorPane = (AnchorPane) loader.load();
        
        VentasHoyController controlador = loader.getController();
        controlador.setUsuario(usuario);
        
        
        return anchorPane;
    }
    
    private AnchorPane loadForm(String vista) throws IOException{
        return (AnchorPane) FXMLLoader.load(getClass().getResource("/Vista/"+vista+".fxml"));
    }

    @FXML
    private void cerrarSesion(ActionEvent event) {
        try {
            //Cargamos la otra ventana
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/Vista/Login.fxml"));
            
            Parent root = loader.load();//cargamos el padre
            Scene scene = new Scene(root);
            Stage stage = new Stage();
            //stage.initModality(Modality.APPLICATION_MODAL);//al abrilo no dejara volver a la ventana anterior sin antes cerralo
            stage.setResizable(false);
            stage.setTitle("Iniciar Sesión");
            stage.setScene(scene);
            //stage.showAndWait();
            stage.show();
            
            Stage myStage = (Stage) this.btnCerrarSesion.getScene().getWindow();
            myStage.close();
            
        } catch (IOException ex) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setHeaderText(null);
            alert.setTitle("ERROR");
            alert.setContentText(ex.getMessage());
            alert.showAndWait();
        }
    }

    @FXML
    private void actionEvent(ActionEvent event) throws IOException {
        Object evt = event.getSource();
        
        if(evt.equals(btnNuevaVenta)){ 
            if(contenedor.getChildren().size() > 1)
                contenedor.getChildren().remove(1); // Revemos Inventario o Clientes
            vistaNuevaVenta.setVisible(true);// mostramos la vista nuevaVenta
        }else if(evt.equals(btnInventario)){
            if(contenedor.getChildren().size() > 1)
                contenedor.getChildren().remove(1); // Removemos VentasHoy o Clientes
            AnchorPane vistaInventario = loadForm("Inventario");
            contenedor.getChildren().add(vistaInventario);
            vistaInventario.setVisible(true);
            vistaNuevaVenta.setVisible(false);
            
        }else if(evt.equals(btnVentasHoy)){
            if(contenedor.getChildren().size() > 1)
                contenedor.getChildren().remove(1);// Removemos Inventario o Clientes
            AnchorPane vistaVentasHoy = loadForm("VentasHoy");
            contenedor.getChildren().add(vistaVentasHoy);
            vistaVentasHoy.setVisible(true);
            vistaNuevaVenta.setVisible(false);
        }else if(evt.equals(btnClientes)){
            if(contenedor.getChildren().size() > 1)
                contenedor.getChildren().remove(1);// Removemos Inventario o VentasHoy
            AnchorPane vistaClientes = loadForm("Clientes");
            contenedor.getChildren().add(vistaClientes);
            vistaClientes.setVisible(true);
            vistaNuevaVenta.setVisible(false);
        }else if(evt.equals(btnPremios)){
            if(contenedor.getChildren().size() > 1)
                contenedor.getChildren().remove(1);
            AnchorPane vistaPremios = loadForm("Premios");
            contenedor.getChildren().add(vistaPremios);
            vistaPremios.setVisible(true);
            vistaNuevaVenta.setVisible(false);
        }
    }
}
