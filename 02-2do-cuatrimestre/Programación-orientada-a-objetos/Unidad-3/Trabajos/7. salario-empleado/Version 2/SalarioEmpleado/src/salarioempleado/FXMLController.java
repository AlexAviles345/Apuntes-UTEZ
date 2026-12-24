/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package salarioempleado;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javax.swing.JOptionPane;

/**
 * FXML Controller class
 *
 *
 */
public class FXMLController implements Initializable {

    private String nombre;
    private int horas;
    private double salario;
    private double[] arregloSalario;
    
    //Arreglos de cada empleado
    private String[] nombresEmpleados = null;
    private int[] horasEmpleados = null;
    private double[] salarioEmpleados = null;
    
    private String tipoEmpleado;
    @FXML
    private Button btnCalcular;
    @FXML
    private TextField textSueldo;
    @FXML
    private TextField textHoras;

    @FXML
    private TextArea textMensajeFinal;
    @FXML
    private Button btnBorrar;
    @FXML
    private Button btnVerEmpleados;
    @FXML
    private TextField textNombre;
    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }    

    @FXML
    private void btnCalcularSalario(ActionEvent event) {
        nombre = this.textNombre.getText();
        salario = Double.parseDouble(this.textSueldo.getText());
        horas = Integer.parseInt(this.textHoras.getText());
        
        if(salario > 0 && horas > 0){
            
            String msj;
            Empleado e = null;
            
            tipoEmpleado = Empleado.tipoEmpleado(horas);
            if( tipoEmpleado.equalsIgnoreCase("EmpleadoHorarioNormal") ){
                EmpleadoHorarioNormal e1 = new EmpleadoHorarioNormal(nombre, salario, horas);
                e1.calcularHoras();
                e1.calcularSalario();
                e = e1;
            }
            else if( tipoEmpleado.equalsIgnoreCase("EmpleadoHorarioDoble")){
                EmpleadoHorarioDoble e2 = new EmpleadoHorarioDoble(nombre, salario, horas);
                e2.calcularHoras();
                e2.calcularSalario();
                e = e2;
            }
            else if( tipoEmpleado.equalsIgnoreCase("EmpleadoHorarioTriple") ){
                EmpleadoHorarioTriple e3 = new EmpleadoHorarioTriple(nombre, salario, horas);
                e3.calcularHoras();
                e3.calcularSalario();
                e = e3;
            }
            
            //Se construye el mensaje final
            msj= e.construirMensajeSalida();
            this.textMensajeFinal.setText(msj);
            
            //Se guarda los valores en arreglos
            nombresEmpleados = Empleado.devolverArregloNombres(nombresEmpleados, e.getNombre());
            horasEmpleados = Empleado.devolverArregloHoras(horasEmpleados, e.getHorasTrabajadas());
            salarioEmpleados = Empleado.devolverArregloSalario(salarioEmpleados, e.getSalarioFinal());
        }
        else{
            JOptionPane.showMessageDialog(null, "Datos incorrectos");
            this.textSueldo.setText("");
            this.textHoras.setText("");
        }
    }

    @FXML
    private void clickBtnBorrar(ActionEvent event) {
        this.textMensajeFinal.setText("");
        this.textSueldo.setText("");
        this.textHoras.setText("");
        this.textNombre.setText("");
    }

    @FXML
    private void clickVerEmpleados(ActionEvent event) {
        String mensaje = Empleado.construirMensajeEmpleados(nombresEmpleados, horasEmpleados, salarioEmpleados);
        System.out.println(mensaje);
        this.textMensajeFinal.setText(mensaje);
    }
    
    
    
}
