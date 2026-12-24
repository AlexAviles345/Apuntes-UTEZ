/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package controlador;

import java.net.URL;
import java.time.LocalDate;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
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
public class ModificarDatosCuentaController implements Initializable {

    private Administrador admin = null;
    private Cliente cliente = null;
    private String tipoUsuario = "";

    private MenuPrincipalController menuPrincipal;
    private Stage stage;

    //Variables que ayudan a guardar los valores en esta ventana
    private String nombres, apellidoPaterno, apellidoMaterno, Direccion, fechaNacimiento, nombreUsuario,
            correoElectronico, contraseña;
    private int diaN, mesN, añoN;

    @FXML
    private TextField textNombres;
    @FXML
    private TextField textApellidoPaterno;
    @FXML
    private TextField textApellidoMaterno;
    @FXML
    private TextField textDireccion;
    @FXML
    private DatePicker dateFechaNacimiento;
    @FXML
    private TextField textNombreUsuario;
    @FXML
    private TextField textCorreoElectronico;
    @FXML
    private Button btnRegresarMenu;
    @FXML
    private PasswordField passwordNuevaContraseña;
    @FXML
    private PasswordField passwordConfirmarContraseña;
    @FXML
    private Button btnConfirmarCambios;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }

    @FXML
    private void clickRegresarMenu(ActionEvent event) {
        verificarCambiosPantalla(true);
    }

    @FXML
    private void clickConfirmarCambios(ActionEvent event) {
        verificarCambiosPantalla(false);
    }

    // Se le asignan estos valores al controller cuando es cambiado a esta pantalla
    public void init(Stage stage, MenuPrincipalController menuPrincipal, Cliente cliente) {
        this.tipoUsuario = cliente.getTipoUsuario();
        this.cliente = cliente;
        this.menuPrincipal = menuPrincipal;
        this.stage = stage;
        construirPantallaModificarDatos();
    }

    public void init(Stage stage, MenuPrincipalController menuPrincipal, Administrador admin) {
        this.tipoUsuario = admin.getTipoUsuario();
        this.admin = admin;
        this.menuPrincipal = menuPrincipal;
        this.stage = stage;
        construirPantallaModificarDatos();
    }

    // Construye la pantalla en base a los datos del usuario
    public void construirPantallaModificarDatos() {
        Usuario usuario = null;

        if (tipoUsuario.equalsIgnoreCase("Cliente")) {
            usuario = cliente;
        } else {
            usuario = admin;
        }

        // Se toman todos los datos para ocuparlos aqui
        nombres = usuario.getNombre();
        apellidoPaterno = usuario.getApellidoPaterno();
        apellidoMaterno = usuario.getApellidoMaterno();
        Direccion = usuario.getDireccion();
        fechaNacimiento = usuario.getFechaNacimiento();
        nombreUsuario = usuario.getUsuarioCuenta();
        correoElectronico = usuario.getCorreoElectronico();
        contraseña = usuario.getContraseña();

        //Se asignan todos los valores a los campos de texto
        this.textNombres.setText(nombres);
        this.textApellidoPaterno.setText(apellidoPaterno);
        this.textApellidoMaterno.setText(apellidoMaterno);
        this.textDireccion.setText(Direccion);
        this.textNombreUsuario.setText(nombreUsuario);
        this.textCorreoElectronico.setText(correoElectronico);
        this.passwordNuevaContraseña.setText("");
        this.passwordConfirmarContraseña.setText("");

        if (!usuario.getFechaNacimiento().equals("")) {
            String[] fecha = fechaNacimiento.split("\\-");
            diaN = Integer.parseInt(fecha[2]);
            mesN = Integer.parseInt(fecha[1]);
            añoN = Integer.parseInt(fecha[0]);
            this.dateFechaNacimiento.setValue(LocalDate.of(añoN, mesN, diaN));
        } else {
            this.dateFechaNacimiento.setValue(null);
        }

        System.out.println("Contraseña: " + usuario.getContraseña() + "\n");
    }

    // Verifica que el usuario haya hecho cambios en la pantalla
    public void verificarCambiosPantalla(boolean irAMenu) {

        Alert alerta = new Alert(Alert.AlertType.CONFIRMATION);

        if (!(nombres.equals(this.textNombres.getText())
                && apellidoPaterno.equals(this.textApellidoPaterno.getText())
                && apellidoMaterno.equals(this.textApellidoMaterno.getText())
                && Direccion.equals(this.textDireccion.getText())
                && fechaNacimiento.equals(this.dateFechaNacimiento.getValue() + "")
                && nombreUsuario.equals(this.textNombreUsuario.getText())
                && correoElectronico.equals(this.textCorreoElectronico.getText()))
                || !(this.passwordNuevaContraseña.getText().equals(""))) {

            // Se crea la alerta
            alerta.setTitle("Confirmación");
            alerta.setHeaderText("¿Desea guardar los cambios?");

            ButtonType btnRespuestaSi = new ButtonType("Sí");
            ButtonType btnRespuestaNo = new ButtonType("No");

            // Se asignan los botones a la alerta
            alerta.getButtonTypes().setAll(btnRespuestaSi, btnRespuestaNo);

            alerta.showAndWait().ifPresent(response -> {
                if (response == btnRespuestaSi) {

                    if (irAMenu) {
                        //Verifica que se haya cambiado la contraseña
                        if (cambiarContraseña()) {
                            if (validarConfirmarContraseña()) {
                                guardarCambios(true);
                                mostrarMenu();
                                this.stage.close();
                            }
                        } else {
                            guardarCambios(false);
                            mostrarMenu();
                            this.stage.close();
                        }
                    } // En caso de presionar solo guardar cambios
                    else {
                        if (cambiarContraseña()) {
                            if (validarConfirmarContraseña()) {
                                guardarCambios(true);
                                mandarNotificacionUsuario(1, "Informacion", "Se ha actualizado la contraseña correctamente");
                            }
                        } else {
                            guardarCambios(false);
                            mandarNotificacionUsuario(1, "Informacion", "Se ha actualizado la informacion correctamente");
                        }
                        construirPantallaModificarDatos();
                    }

                } else if (response == btnRespuestaNo) {
                    if (irAMenu) {
                        mostrarMenu();
                        this.stage.close();
                    }
                }
            });

        } else {
            if (irAMenu) {
                mostrarMenu();
                this.stage.close();
            } else {
                mandarNotificacionUsuario(1, "Informacion", "No ha realizado ningun cambio");
            }
        }

    }

    // Se encarga de mostrar el menu
    public void mostrarMenu() {
        if (tipoUsuario.equalsIgnoreCase("Cliente")) {
            menuPrincipal.show(cliente);
        } else {
            menuPrincipal.show(admin);
        }
    }

    //Guarda los cambios que se hayan realizado en la pantalla
    public void guardarCambios(boolean cambioContraseña) {
        String nombre, nombre2, apellidoP, apellidoM, direccion, fechaNacimiento, nombreUsuario, correoElectronico, contraseña;

        nombre = this.textNombres.getText();
        apellidoP = this.textApellidoPaterno.getText();
        apellidoM = this.textApellidoMaterno.getText();
        direccion = this.textDireccion.getText();
        fechaNacimiento = this.dateFechaNacimiento.getValue() + "";
        nombreUsuario = this.textNombreUsuario.getText();
        correoElectronico = this.textCorreoElectronico.getText();
        contraseña = this.passwordNuevaContraseña.getText();

        if (tipoUsuario.equals("Cliente")) {
            cliente.setNombre(nombre);
            cliente.setApellidoPaterno(apellidoP);
            cliente.setApellidoMaterno(apellidoM);
            cliente.setDireccion(direccion);
            cliente.setFechaNacimiento(fechaNacimiento);
            cliente.setUsuarioCuenta(nombreUsuario);
            cliente.setCorreoElectronico(correoElectronico);
            cliente.crearNombreCompleto();
            if (cambioContraseña) {
                cliente.setContraseña(contraseña);
            }
        } else {
            admin.setNombre(nombre);
            admin.setApellidoPaterno(apellidoP);
            admin.setApellidoMaterno(apellidoM);
            admin.setDireccion(direccion);
            admin.setFechaNacimiento(fechaNacimiento);
            admin.setUsuarioCuenta(nombreUsuario);
            admin.setCorreoElectronico(correoElectronico);
            admin.crearNombreCompleto();
            if (cambioContraseña) {
                admin.setContraseña(contraseña);
            }
        }

    }

    // Valida que los campos de modificar la contraseña sean iguales
    public boolean validarConfirmarContraseña() {

        boolean contraseñaConfirmada = false;
        String campo1 = this.passwordNuevaContraseña.getText(), campo2 = this.passwordConfirmarContraseña.getText();

        if (!campo2.equals("")) {
            if (!campo1.equals(campo2)) {
                mandarNotificacionUsuario(2, "Advertencia", "Las contraseñas no coinciden");
                contraseñaConfirmada = false;
            } else {
                contraseñaConfirmada = true;
            }
        } else {
            mandarNotificacionUsuario(2, "Advertencia", "Confirme la nueva contraseña");
        }

        return contraseñaConfirmada;
    }

    // Valida que se haya escrito una nueva contraseña anteriormente
    public boolean cambiarContraseña() {

        boolean camposLlenos = false;
        String campo1 = this.passwordNuevaContraseña.getText();

        if (!campo1.equals("")) {
            camposLlenos = true;
        } 
        return camposLlenos;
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
