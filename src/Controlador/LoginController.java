/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package Controlador;

import Modelo.Usuario;
import Modelo.UsuarioDAO;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javax.swing.JOptionPane;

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

    
    Usuario lg = new Usuario();
    UsuarioDAO login = new UsuarioDAO();
    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }    

    @FXML
    private void actionEvent(ActionEvent e) {
        Object evt = e.getSource();
        if(btnIngresar.equals(evt)){
            String usuario = txtUser.getText();
        String pass = String.valueOf(txtPassword.getText());
        if (!"".equals(usuario) || !"".equals(pass)) {
            
            lg = login.log(usuario, pass);
            if (lg.getCorreo()!= null && lg.getPassword() != null) {
                JOptionPane.showMessageDialog(null, "Usuario y contraseña Correcto");
                System.out.println("id: "+lg.getId());
                System.out.println("usuario: "+lg.getUsuario());
                System.out.println("correo: "+lg.getCorreo());
                System.out.println("password: "+lg.getPassword());
            }else{
                JOptionPane.showMessageDialog(null, "Usuario o la Contraseña incorrecta");
            }
        }
        }
    }
    
}
