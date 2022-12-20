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
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 * FXML Controller class
 *
 * @author jorge
 */
public class MainController implements Initializable {

    @FXML
    private Button btnCerrarSesion;
    @FXML
    private Button btnNuevaVenta;
    @FXML
    private Button btnInventario;
    @FXML
    private Button btnVentasHoy;
    @FXML
    private StackPane contenedor;

    @FXML
    private Label txtNombre;
    public String getTxtNombre() {
        return txtNombre.getText();
    }
    
    private AnchorPane vistaInventario;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        try {
            vistaInventario = loadForm("/Vista/Inventario.fxml");   
            contenedor.getChildren().addAll(vistaInventario);
            vistaInventario.setVisible(true);
        } catch (IOException ex) {
            Logger.getLogger(MainController.class.getName()).log(Level.SEVERE, null, ex);
        }
    }    
    
    private AnchorPane loadForm(String url) throws IOException{    
        return (AnchorPane) FXMLLoader.load(getClass().getResource(url));    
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
    private void actionEvent(ActionEvent event) {
        Object evt = event.getSource();
        
        if(evt.equals(btnNuevaVenta)){
            
        }else if(evt.equals(btnInventario)){
            
        }else if(evt.equals(btnVentasHoy)){
            
        }
    }

    void initAttributtes(Usuario usuario) {
        this.txtNombre.setText(usuario.getNombre());
    }
    
    
}
