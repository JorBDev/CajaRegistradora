/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMain.java to edit this template
 */
package cajaregistradora;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;

/**
 *
 * @author jorge
 */
public class CajaRegistradora extends Application {
    
    @Override
    public void start(Stage stage) throws Exception {
        Parent root = FXMLLoader.load(getClass().getResource("/Vista/Login.fxml"));
        
        Scene scene = new Scene(root);
        System.out.println(""+getClass().getResource("").getPath());
        Image icon = new Image(getClass().getResourceAsStream("/imagenes/logo2.png"));

        stage.getIcons().add(icon);
        
        stage.setResizable(false);
        stage.setTitle("Iniciar Sesión");
        
        stage.setScene(scene);
        stage.show();
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        launch(args);
    }
        
    
}
