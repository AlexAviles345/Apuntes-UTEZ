/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package calculadora;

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

    CalcularOperacion operacion = new CalcularOperacion();
    
    @FXML
    private Button btnSumar;
    @FXML
    private Button btnNum1;
    @FXML
    private Button btnNum2;
    @FXML
    private Button btnNum3;
    @FXML
    private Button btnNum4;
    @FXML
    private Button btnNum5;
    @FXML
    private Button btnNum6;
    @FXML
    private Button btnNum7;
    @FXML
    private Button btnNum8;
    @FXML
    private Button btnNum9;
    @FXML
    private Button btnNum0;
    @FXML
    private Button btnRestar;
    @FXML
    private Button btnMultiplicar;
    @FXML
    private Button btnDividir;
    @FXML
    private Button BtnIgual;
    @FXML
    private TextField textOperaciones;
    @FXML
    private Button btnPunto;
    @FXML
    private Button btnBorrar;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }    

    @FXML
    private void clickBtnSumar(ActionEvent event) {
        definirOperacion("suma", " + ");
        desabilitarBtnPuntoDecimal();
    }

    @FXML
    private void clickBtnNum1(ActionEvent event) {
        agregarNum("1");
    }

    @FXML
    private void clickBtnNum2(ActionEvent event) {
        agregarNum("2");
    }

    @FXML
    private void clickBtnNum3(ActionEvent event) {
        agregarNum("3");
    }

    @FXML
    private void clickBtnNum4(ActionEvent event) {
        agregarNum("4");
    }

    @FXML
    private void clickBtnNum5(ActionEvent event) {
        agregarNum("5");
    }

    @FXML
    private void clickBtnNum6(ActionEvent event) {
        agregarNum("6");
    }

    @FXML
    private void clickBtnNum7(ActionEvent event) {
        agregarNum("7");
    }

    @FXML
    private void clickBtnNum8(ActionEvent event) {
        agregarNum("8");
    }

    @FXML
    private void clickBtnNum9(ActionEvent event) {
         agregarNum("9");
    }

    @FXML
    private void clickCtnNum0(ActionEvent event) {
         agregarNum("0");
    }

    @FXML
    private void clickBtnRestar(ActionEvent event) {
        definirOperacion("resta", " - ");
        desabilitarBtnPuntoDecimal();
    }

    @FXML
    private void clickBtnMultiplicar(ActionEvent event) {
        definirOperacion("multiplicacion", " x ");
        desabilitarBtnPuntoDecimal();
    }

    @FXML
    private void clickBtnDividir(ActionEvent event) {
        definirOperacion("division", " / ");
        desabilitarBtnPuntoDecimal();
    }

    @FXML
    private void clickBtnIgual(ActionEvent event) {
        operacion.crearCadenaOperacion(" = ");
        operacion.realizarOperacion();
        operacion.desabilitarPuntoDecimal(false);
        desabilitarBotones(false);
        desabilitarBtnPuntoDecimal();
        this.textOperaciones.setText(operacion.devolverCadenaOperacion());
    }
    
    @FXML
    private void clickBtnPunto(ActionEvent event) {
        agregarNum(".");
        desabilitarBtnPuntoDecimal();
    }

    @FXML
    private void clickBtnBorrar(ActionEvent event) {
        operacion.reiniciarValores();
        this.textOperaciones.setText(operacion.devolverCadenaOperacion());
        desabilitarBotones(false);
        btnPunto.setDisable(false);
    }
    
    //Metodo para agregar un nuevo numero
    public void agregarNum( String num ){
        operacion.crearNumero(num);
        operacion.crearCadenaOperacion(num);
        this.textOperaciones.setText(operacion.devolverCadenaOperacion());
    }
    
    // Metodo para definir la operacion a realizar
    public void definirOperacion( String tipoOperacion, String signo ){
        operacion.crearCadenaOperacion(signo);
        operacion.definirOperacion(tipoOperacion);
        this.textOperaciones.setText(operacion.devolverCadenaOperacion());
        //Desabilita los botones para no ingresar una nueva operación
        desabilitarBotones(true);
    }
    
    // Metodo para desabilitar los botones cuando se haya escrito una operacion
    public void desabilitarBotones(boolean estado){
        btnSumar.setDisable(estado);
        btnRestar.setDisable(estado);
        btnMultiplicar.setDisable(estado);
        btnDividir.setDisable(estado);
    }

    public void desabilitarBtnPuntoDecimal(){
        if(!operacion.puntoDecimalActivado()){
            btnPunto.setDisable(false);
        }
        else{
            btnPunto.setDisable(true);
        }
    }

}
