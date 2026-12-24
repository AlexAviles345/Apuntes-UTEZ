/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package joyeria;

import controlador.LoginController;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import modelo.*;

/**
 *
 *
 */
public class Joyeria extends Application{

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        launch(args);   
    }
    
    @Override
    public void start(Stage PrimaryStage) throws Exception {
        
        // Se crea el arreglo de administrador
        Administrador[] administradores = new Administrador[1];
        administradores[0] = new Administrador(0, "admin", true, "admin@example.com", "demo-admin");
        administradores[0].setCantidadDinero(50000);
        administradores[0].setFechaNacimiento("2000-01-01");
        
        //Se crea el arreglo de clientes
        Cliente[] clientes = new Cliente[1];
        clientes[0] = new Cliente(0, "cliente", true, "cliente@example.com", "demo-cliente");
        clientes[0].setCantidadDinero(50000);
        clientes[0].setFechaNacimiento("2000-01-01");
        
        // Se crea el arreglo de los articulos
        Articulo[] articulos = null;
        
        // Cargar el archivo FXML del login
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/vista/LoginFXML.fxml"));
        // Configurar el escenario (Stage)
        Parent root = loader.load();
        Scene scene = new Scene(root); // Se crea la escena
        PrimaryStage.setScene(scene);  // Se le asigna la escena al primer Stage de la app    
        PrimaryStage.setTitle("Login"); //Se le pone un titulo
        LoginController controller = loader.getController(); //Obtiene el controlador del login
        /* 
        Al controlador cargado de la clase menu principal, se le manda el primer stage que se ejecuta
        cuando inicia la aplicacion
        */
        controller.setStage(PrimaryStage, administradores, clientes, articulos); 
        PrimaryStage.show(); // Se muestra el primer stage de la aplicacion
    }
}
