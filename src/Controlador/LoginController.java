/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package Controlador;

import Modelo.Conexion;
import Modelo.Usuario;
import Modelo.UsuarioDAO;
import java.io.IOException;
import java.net.URL;
import java.sql.Connection;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

/**
 * FXML Controller class
 *
 * @author jorge
 */
public class LoginController implements Initializable {

    @FXML
    private TextField txtUser;
    @FXML
    private PasswordField txtPassword;
    @FXML
    private TextField txtPasswordMask;
    @FXML
    private CheckBox checkViewPassword;
    @FXML
    private Button btnIngresar;
    @FXML
    private HBox contenedorLogin;
    @FXML
    private AnchorPane contenedorError;
    
    Usuario lg = new Usuario();
    UsuarioDAO login = new UsuarioDAO();
    
    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        Connection con = new Conexion().getConexion();
        if(con == null)
            mostrarError();
    }    

    @FXML
    private void actionEvent(ActionEvent e) {
        Object evt = e.getSource();
        if(btnIngresar.equals(evt)){
            iniciarSesion();
        }
    }
    
    private void mostrarLogin() {
        contenedorLogin.setVisible(true);
        contenedorError.setVisible(false);
    }
    
    private void mostrarError() {
        contenedorLogin.setVisible(false);
        contenedorError.setVisible(true);
    }
    
    private void abrirVentana(String vista,Usuario usuario){
        try {
                //Cargamos la otra ventana
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/Vista/"+vista+".fxml"));

                Parent root = loader.load();//cargamos el padre

                Scene scene = new Scene(root);
                Stage stage = new Stage();
                
                Image icon = new Image(getClass().getResourceAsStream("/imagenes/logo2.png"));        
                stage.getIcons().add(icon);
                stage.setResizable(false);
                stage.setScene(scene);
                stage.show();
                
                //con el loader puedemos cargar el controlador de esa vista
                MainController controlador = loader.getController();
                controlador.initAttributtes(usuario);
                
                //stage.setOnCloseRequest(e -> controlador.closeWindows());

                Stage myStage = (Stage) this.btnIngresar.getScene().getWindow();
                myStage.close();
                
                // Cerrar ventana anterior
                //Stage old = (Stage) btnIngresar.getScene().getWindow();
                //old.close();

            } catch (IOException ex) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setHeaderText(null);
                alert.setTitle("ERROR");
                alert.setContentText(ex.getMessage());
                alert.showAndWait();
            }
    }

    @FXML
    private void passwordEnter(KeyEvent event) {
        if(event.getCode() == KeyCode.ENTER){
            String password = txtPassword.getText();
            if(password.length() > 0) {
                iniciarSesion();
            }
        }
    }
    
    private void iniciarSesion(){
        String usuario = txtUser.getText();
        String pass = String.valueOf(txtPassword.getText());
        if (!"".equals(usuario) || !"".equals(pass)) {
            lg = login.log(usuario, pass);
            if (lg.getUsuario()!= null && lg.getPassword() != null) {
                abrirVentana("Main", lg);
            }else{
                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Información");
                alert.setHeaderText(null);
                alert.setContentText("Usuario o contraseña incorrecta");
                alert.showAndWait();
            }
        }
    }

    @FXML
    private void reintentarConexion(ActionEvent event) {
        Connection con = new Conexion().getConexion();
        if(con != null)
            mostrarLogin();
    }
    
}
