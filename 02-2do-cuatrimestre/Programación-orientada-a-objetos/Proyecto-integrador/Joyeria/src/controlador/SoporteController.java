/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package controlador;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.stage.Stage;

/**
 * FXML Controller class
 *
 *
 */
public class SoporteController implements Initializable {

    private MenuPrincipalController menu;
    private Stage stage;
    
    @FXML
    private Button btnRegresarMenu;
    
    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }    
    
    // Inicializar la ventana
    public void init(Stage stage, MenuPrincipalController menu ) {
        this.menu = menu;
        this.stage = stage;
    }

    @FXML
    private void clickRegresarMenu(ActionEvent event) {
        menu.show();
        this.stage.close();
    }
    
}
