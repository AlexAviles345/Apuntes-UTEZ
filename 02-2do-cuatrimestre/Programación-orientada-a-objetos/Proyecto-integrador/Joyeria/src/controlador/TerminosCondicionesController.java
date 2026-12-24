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
public class TerminosCondicionesController implements Initializable {

    private MenuPrincipalController menu = null;
    private ComprarArticulosController comprarArticulos = null;
    private Stage stage;
    
    private String tipoPantalla = "";
    
    @FXML
    private Button btnRegresar;
    
    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }    

    // Inicializa la ventana cuando viene del menu
    public void init(Stage stage, MenuPrincipalController menu, String tipoPantalla) {
        this.tipoPantalla = tipoPantalla;
        this.menu = menu;
        this.stage = stage;
    }
    
    // Inicializa la ventana cuando de la ventana de comprar articulos
    public void init(Stage stage, ComprarArticulosController comprarArticulos, String tipoPantalla) {
        this.tipoPantalla = tipoPantalla;
        this.comprarArticulos = comprarArticulos;
        this.stage = stage;
    }
    
    @FXML
    private void clickRegresar(ActionEvent event) {
        if(this.tipoPantalla.equalsIgnoreCase("Menu")){
            menu.show();
        }
        else if(this.tipoPantalla.equalsIgnoreCase("ComprarArticulos")){
            comprarArticulos.show();
        }
        this.stage.close();
    }
    
}
