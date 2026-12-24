/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package controlador;

import java.io.IOException;
import javafx.fxml.FXMLLoader;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import modelo.*;

/**
 * FXML Controller class
 *
 *
 */
public class LoginController implements Initializable {

    Administrador[] administradores = null;
    Cliente[] clientes = null;
    Articulo[] articulos = null;
//    administradores[0] = new Administrador("admin", true, "admin@example.com", "demo-admin");
    //"admin", true, "admin@example.com", "demo-admin"
    
    
    private Stage stage;
    
    @FXML
    private Button btnIniciarSesion;
    @FXML
    private TextField textUsuario;
    @FXML
    private TextField textContraseña;
    @FXML
    private Text btnCrearCuenta;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }    
    
    public void setStage(Stage primaryStage, Administrador[] administradores, Cliente[] clientes, Articulo[] articulos){
        stage = primaryStage;
        this.administradores = administradores;
        this.clientes = clientes;
        this.articulos = articulos;
    }

    @FXML
    private void IniciarSesion(ActionEvent event) throws IOException {
        Alert alert = null;
        //Se obtiene el usuario y contraseña de los cuadros de texto
        String usuario = this.textUsuario.getText();
        String contraseña = this.textContraseña.getText();
        
        boolean usuarioEncontrado = false;
        boolean contraseñaCorrecta = false;
        String tipoUsuario = "";
        int arregloUsuario = 0; // Identifica al usuario dentro de los arreglos de administradores o clientes
        
        //Busca en los administradores
        if(administradores != null){
            for(int i = 0; i < administradores.length; i++){
                if(usuario.equalsIgnoreCase(administradores[i].getUsuarioCuenta()) || 
                        usuario.equalsIgnoreCase(administradores[i].getCorreoElectronico())){
                    
                    usuarioEncontrado = true;
                    if(contraseña.equals(administradores[i].getContraseña())){
                        tipoUsuario = administradores[i].getTipoUsuario();
                        arregloUsuario = i;
                        contraseñaCorrecta = true;
                        break;
                    }
                    if(!contraseña.equals("")){
                            alert = new Alert(AlertType.ERROR);
                            alert.setTitle("Alerta");
                            alert.setHeaderText("La contraseña es incorrecta");
                            //alert.setContentText(null);
                            alert.showAndWait();
                            this.textContraseña.setText("");
                    }
                } 
            }
        }
        
        //Busca en los clientes
        if(clientes != null && usuarioEncontrado == false){
            for(int i = 0; i < clientes.length; i++){
                if(usuario.equalsIgnoreCase(clientes[i].getUsuarioCuenta()) || 
                        usuario.equalsIgnoreCase(clientes[i].getCorreoElectronico())){
                    
                    usuarioEncontrado = true;
                    if(contraseña.equals(clientes[i].getContraseña())){
                        tipoUsuario = clientes[i].getTipoUsuario();
                        arregloUsuario = i;
                        contraseñaCorrecta = true;
                        break;
                    }
                    else{
                        if(!contraseña.equals("")){
                            alert = new Alert(AlertType.ERROR);
                            alert.setTitle("Alerta");
                            alert.setHeaderText("La contraseña es incorrecta");
                            //alert.setContentText(null);
                            alert.showAndWait();
                            this.textContraseña.setText("");
                        }
                    }
                } 
            }
        }
        
        // Opciones en caso de intentar logearse
        if(!usuario.equals("") && !contraseña.equals("")){
            if(usuarioEncontrado == true && contraseñaCorrecta == true){
                if(tipoUsuario.equalsIgnoreCase("Cliente") && clientes[arregloUsuario].isEstado() == false ){
                    mandarNotificacionUsuario(2, "Error", "Se ha suspendido tu cuenta, para obtener mas información contacte a un administrador");
                }
                else{
                    abrirSesion(tipoUsuario, arregloUsuario);  
                }        
            }
            else{
                if(usuarioEncontrado == false){
                    alert = new Alert(AlertType.ERROR);
                    alert.setTitle("Error");
                    alert.setHeaderText("No se ha encontrado el usuario");
                    //alert.setContentText(null);
                    alert.showAndWait();
                    this.textUsuario.setText("");
                    this.textContraseña.setText("");
                }
            }
            contraseñaCorrecta = false;
            usuarioEncontrado = false;
        }
        else{
            alert = new Alert(AlertType.WARNING);
            alert.setTitle("Adventencia");
            alert.setHeaderText("Rellene todos los campos");
            //alert.setContentText(null);
            alert.showAndWait();
        }
        
    }

    @FXML
    private void clickCrearCuenta(MouseEvent event) throws IOException {
        // Cargar el archivo FXML de la pantalla de crear cuenta
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/vista/CrearCuentaFXML.fxml"));
        // se crea el root y se le asigna el loader
        Parent root = loader.load();

        Scene scene = new Scene(root);  // Se crea la escena
        
        // Se crea el stage y se le asigna una escena
        Stage stage = new Stage();
        stage.setScene(scene);
        stage.setTitle("Crear cuenta"); //Se le pone un titulo
        
        CrearCuentaController controller = loader.getController(); //Obtiene el controlador del menu principal
        
        /*
        Al controlador cargado de la clase menu principal, se le manda el stage creado aqui
        y se le manda el controlador del login
        */
        //stage.show(); // Se muestra la escena creada de la pantalla de crear cuenta
        controller.init(stage, this, articulos, administradores,clientes);
        
        stage.show(); // Se muestra la escena creada del menu´principal
        this.stage.close(); //Se cierra la escena de inicio de sesión
    }
    
    // Si el usuario y la contraseña fueron correctos, se ejecutara este metodo
    public void abrirSesion( String tipoUsuario, int arregloUsuario ) throws IOException{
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
        //stage.show(); // Se muestra la escena creada del menu´principal
        if(tipoUsuario.equals("Cliente"))
        {
            controller.init(stage, this, articulos, clientes[arregloUsuario], arregloUsuario);
        }
        else{
            controller.init(stage, this, articulos, clientes , administradores[arregloUsuario], arregloUsuario);
        }
        
        stage.show(); // Se muestra la escena creada del menu´principal
        this.stage.close(); //Se cierra la escena de inicio de sesión
    }
    
    // Muestra la ventana cuando viene de la pantalla de crear cuenta
    public void show() {
        this.textUsuario.setText("");
        this.textContraseña.setText("");
        this.stage.show();
    }
    
    // Muestra la ventana cuando viene de la pantalla del menu principal siendo cliente
    public void show( Articulo[] articulos, Cliente cliente ) {
        this.articulos = articulos;
        
        if(cliente.getIdCuenta() == clientes.length)
        {
            clientes = Cliente.agregarNuevoCliente(clientes, cliente);
        }
        else{
            this.clientes[cliente.getIdCuenta()] = cliente;
        }
        
        this.textUsuario.setText("");
        this.textContraseña.setText("");
        this.stage.show();
    }
    
    // Muestra la ventana cuando viene de la pantalla del menu principal siendo cliente
    public void show( Articulo[] articulos, Administrador admin, Cliente[] clientes ) {
        this.articulos = articulos;
        this.administradores[admin.getIdCuenta()] = admin;
        this.clientes = clientes;
        this.textUsuario.setText("");
        this.textContraseña.setText("");
        this.stage.show();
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
