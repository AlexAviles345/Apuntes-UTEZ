/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package ejemplo;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;

/**
 * FXML Controller class
 *
 *
 */
public class FXMLController implements Initializable {

    @FXML
    private Button BtnClick1;
    @FXML
    private TextField textFieldNum1;
    @FXML
    private TextField textFieldNum2;
    @FXML
    private TextField textFieldResultado;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }    

    @FXML
    private void Click(ActionEvent event) {
        int Opc1 = Integer.parseInt(this.textFieldNum1.getText());
        int Opc2 = Integer.parseInt(this.textFieldNum2.getText());
        
        Suma suma = new Suma(Opc1, Opc2);
        
        this.textFieldResultado.setText(String.valueOf(suma.suma()));
        
    }
    
}
