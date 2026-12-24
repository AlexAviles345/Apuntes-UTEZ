/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package controlador;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.DatePicker;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import modelo.*;

/**
 * FXML Controller class
 *
 *
 */
public class CrearCuentaController implements Initializable {

    private Administrador[] admins = null;
    private Cliente[] clientes = null;
    private Articulo[] articulos = null;

    private LoginController loginController;
    private Stage stage;

    //Variables de apoyo
    private String nombres = "", apellidoPaterno = "", apellidoMaterno = "", direccion = "", fechaNacimiento = "",
            correoElectronico = "", nombreUsuario = "", contraseña = "", confirmarContraseña = "";
    //private int idCliente = 0;

    @FXML
    private Button btnRegresarMenu;
    @FXML
    private TextField textNombres;
    @FXML
    private Button btnCrearCuenta;
    @FXML
    private TextField textApellidoPaterno;
    @FXML
    private TextField textApellidoMaterno;
    @FXML
    private TextField textDireccion;
    @FXML
    private DatePicker dateFechaNacimiento;
    @FXML
    private TextField textCorreoElectronico;
    @FXML
    private TextField textNombreUsuario;
    @FXML
    private PasswordField textContraseña;
    @FXML
    private PasswordField textConfirmarContraseña;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }

    @FXML
    private void clickRegresarMenu(ActionEvent event) {
        loginController.show();
        this.stage.close();
    }

    @FXML
    private void clickCrearCuenta(ActionEvent event) throws IOException {
        obtenerDatos();
        if (verificarDatos()) {
            guardarDatosCliente();
        }
    }

    // Se le asignan estos valores al controller cuando es cambiado a esta pantalla
    public void init(Stage stage, LoginController loginController, Articulo[] articulos, Administrador[] admins, Cliente[] clientes) {
        this.loginController = loginController;
        this.clientes = clientes;
        this.admins = admins;
        this.articulos = articulos;
        this.stage = stage;
    }

    // Se encarga de obtener todos los datos de los cuadros de texto
    public void obtenerDatos() {
        nombres = this.textNombres.getText();
        apellidoPaterno = this.textApellidoPaterno.getText();
        apellidoMaterno = this.textApellidoMaterno.getText();;
        direccion = this.textDireccion.getText();
        fechaNacimiento = this.dateFechaNacimiento.getValue() + "";
        correoElectronico = this.textCorreoElectronico.getText();
        nombreUsuario = this.textNombreUsuario.getText();
        contraseña = this.textContraseña.getText();
        confirmarContraseña = this.textConfirmarContraseña.getText();
    }

    //Verifica que no existan campos vacios o incorrectos al ingresar datos
    public boolean verificarDatos() {

        boolean crearCuenta = false;
        int idCliente = Cliente.buscarDatosCuenta(clientes, nombreUsuario, correoElectronico);
        int idAdmin = Administrador.buscarDatosCuenta(admins, nombreUsuario, correoElectronico);
        String tipoError = "";

        // Se verifica que los espacios no esten en blanco
        if (!nombres.equals("")
                && !apellidoPaterno.equals("")
                && !apellidoMaterno.equals("")
                && !direccion.equals("")
                && !fechaNacimiento.equals("")
                && !correoElectronico.equals("")
                && !nombreUsuario.equals("")) {

            // Se verifica que el usuario y correo electronico no esten ocupados
            if ( idCliente != -1 || idAdmin != -1 ) {
                
                int idApoyo;
                if(idCliente != -1){
                    idApoyo = idCliente;
                }
                else{
                    idApoyo = idAdmin;
                }
                
                if ((nombreUsuario.equals(clientes[idApoyo].getUsuarioCuenta()) && correoElectronico.equals(clientes[idApoyo].getCorreoElectronico())) || 
                        (nombreUsuario.equals(admins[idApoyo].getUsuarioCuenta()) && correoElectronico.equals(admins[idApoyo].getCorreoElectronico()))) {
                    
                    mandarNotificacionUsuario(2, "Advertencia", "El usuario y el correo electronico ya estan ocupados por alguien mas");
                    
                } else if (nombreUsuario.equals(clientes[idApoyo].getUsuarioCuenta()) ||
                        nombreUsuario.equals(admins[idApoyo].getUsuarioCuenta())) {
                    
                    mandarNotificacionUsuario(2, "Advertencia", "El usuario ya está ocupado por alguien mas");
                    
                } else if (correoElectronico.equals(clientes[idApoyo].getCorreoElectronico()) || 
                        correoElectronico.equals(admins[idApoyo].getCorreoElectronico())) {
                    
                    mandarNotificacionUsuario(2, "Advertencia", "El correo ya pertenece a otra cuenta");
                    
                }

            } else {
                // Valida que la contraseña esté bein escrita
                if (validarConfirmarContraseña()) {
                    crearCuenta = true;
                }
                
            }

        } else {
            mandarNotificacionUsuario(2, "Advertencia", "Por favor, complete todos los campos");
        }

        return crearCuenta;

    }

    // Valida que los campos de modificar la contraseña sean iguales
    public boolean validarConfirmarContraseña() {

        boolean contraseñaConfirmada = false;
        String campo1 = this.textContraseña.getText(), campo2 = this.textConfirmarContraseña.getText();

        if (!campo2.equals("")) {
            if (!campo1.equals(campo2)) {
                mandarNotificacionUsuario(2, "Advertencia", "Las contraseñas no coinciden");
                contraseñaConfirmada = false;
            } else {
                contraseñaConfirmada = true;
            }
        } else {
            mandarNotificacionUsuario(2, "Advertencia", "Confirme la contraseña");
        }

        return contraseñaConfirmada;
    }

    // Se encarga de obtener todos los datos de los cuadros de texto
    public void guardarDatosCliente() throws IOException {

        // Se crea el nuevo usuario
        Cliente cliente = new Cliente(this.clientes.length, nombres, apellidoPaterno, apellidoMaterno, fechaNacimiento,
                direccion, nombreUsuario, true, correoElectronico, contraseña);

        this.clientes = Cliente.agregarNuevoCliente(clientes, cliente);

        abrirSesion("Cliente", this.clientes.length - 1);

    }

    // Si el usuario y la contraseña fueron correctos, se ejecutara este metodo
    public void abrirSesion(String tipoUsuario, int arregloUsuario) throws IOException {
        // Cargar el archivo FXML del menu principal
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/vista/MenuPrincipalFXML.fxml"));
        // se crea el root y se le asigna el loader
        Parent root = loader.load();

        Scene scene = new Scene(root);  // Se crea la escena

        // Se crea el stage y se le asigna una escena
        Stage stage = new Stage();
        stage.setScene(scene);
        stage.setTitle("Menu Principal"); //Se le pone un titulo

        MenuPrincipalController controller = loader.getController(); //Obtiene el controlador del menu principal

        /*
        Al controlador cargado de la clase menu principal, se le manda el stage creado aqui
        y se le manda el controlador del login
         */
        controller.init(stage, loginController, articulos, clientes[arregloUsuario], arregloUsuario);

        stage.show(); // Se muestra la escena creada del menu´principal
        this.stage.close(); //Se cierra la escena de inicio de sesión
    }

    // Le manda alentas de informacion al usuario
    public void mandarNotificacionUsuario(int tipoMsj, String titulo, String msj) {
        Alert alerta2 = null;

        switch (tipoMsj) {
            case 1:
                alerta2 = new Alert(Alert.AlertType.INFORMATION);
                break;
            case 2:
                alerta2 = new Alert(Alert.AlertType.WARNING);
                break;
            default:
                System.out.println("Error al seleccionar el tipo de advertencia");
                break;
        }

        alerta2.setTitle(titulo);
        alerta2.setHeaderText(msj);
        //alert.setContentText(null);
        alerta2.showAndWait();

    }

}
