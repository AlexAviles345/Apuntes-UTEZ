/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package salarioempleado;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
/**
 *
 *
 */
public class SalarioEmpleado extends Application{

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        launch(args);
    }
    
    @Override
    public void start(Stage PrimaryStage) throws Exception {
        // Cargar el archivo FXML
        Parent root = FXMLLoader.load(getClass().getResource("VistaFXML.fxml"));
        // Configurar el escenario (Stage)
        Scene scene = new Scene(root);
        PrimaryStage.setScene(scene);      
        PrimaryStage.setTitle("Calcular salario de empleado");
        // Mostrar la ventana
        PrimaryStage.show();
    }
}
