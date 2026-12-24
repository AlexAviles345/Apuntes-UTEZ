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
import javafx.scene.control.ButtonType;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import modelo.*;

/**
 * FXML Controller class
 *
 *
 */
public class InformacionArticuloController implements Initializable {

    private Administrador admin = null;
    private Cliente cliente = null;
    private Articulo articulo = null; //En esta clase se inicializa el arreglo articulos
    private String tipoUsuario = "";
    private int idUsuario; // Posicion del usuario dentro del arreglo de clientes o administradores

    private MenuPrincipalController menuPrincipal;
    private Stage stage;
    String cadena;

    @FXML
    private Text textNombreArticulo;
    @FXML
    private Button btnComprarArticulo;
    @FXML
    private Text txtFechaArticulo;
    @FXML
    private Text textPrecioArticulo;
    @FXML
    private Text textUnidadesDisponibles;
    @FXML
    private Text textDescripcion;
    @FXML
    private ImageView imgArticulo;
    @FXML
    private Button btnAgregarCarrito;
    @FXML
    private Button btnRegresarMenu;
    @FXML
    private Button btnBajarCantidadPiezas;
    @FXML
    private TextField textCantidadPiezasArticulos;
    @FXML
    private Button btnSubirCantidadPiezas;
    @FXML
    private Text textPrecioAnterior;
    @FXML
    private Text textDescuentosDisponibles;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }

    @FXML
    private void clickComprarArticulo(ActionEvent event) throws IOException {

        // Cargar el archivo FXML del menu principal
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/vista/ComprarArticulosFXML.fxml"));
        // se crea el root y se le asigna el loader
        Parent root = loader.load();

        Scene scene = new Scene(root);  // Se crea la escena

        // Se crea el stage y se le asigna una escena
        Stage stage = new Stage();
        stage.setScene(scene);
        stage.setTitle("Comprar articulo"); //Se le pone un titulo

        ComprarArticulosController controller = loader.getController(); //Obtiene el controlador de la ventana de articulo
        
        articulo.setCantidadAComprar(Integer.parseInt(this.textCantidadPiezasArticulos.getText()));
        /*
        Al controlador cargado de la clase InformacionArticuloController, se le manda el stage creado aqui
        y se le manda el controlador del Menu principal
         */
        //stage.show(); // Se muestra la escena creada del InformacionArticuloController
        if(tipoUsuario.equals("Cliente"))
        {
            controller.init(stage, this, menuPrincipal, articulo, cliente);
        }
        else{
            controller.init(stage, this, menuPrincipal, articulo, admin);
        }

        stage.show(); // Se muestra la escena creada del menu´principal
        this.stage.close(); //Se cierra la escena de inicio de sesión

    }

    @FXML
    private void clickAgregarCarrito(ActionEvent event) {

        int cantidadSeleccionada = Integer.parseInt(this.textCantidadPiezasArticulos.getText());

        // Se crea la alerta
        Alert alerta = new Alert(Alert.AlertType.CONFIRMATION);
        alerta.setTitle("Confirmación");
        alerta.setHeaderText("¿Está seguro que desea agregar este articulo al carrito?");

        ButtonType btnRespuestaSi = new ButtonType("Sí");
        ButtonType btnRespuestaNo = new ButtonType("No");

        // Se asignan los botones a la alerta
        alerta.getButtonTypes().setAll(btnRespuestaSi, btnRespuestaNo);

        // Se busca si existe el articulo dentro del carrito de articulos del usuario 
        Usuario user;
        if (admin == null) {
            user = cliente;
        } else {
            user = admin;
        }

        // En caso de que el cliente todavia no tenga guardado en su carrito el articulo seleccionado
        // O si lo tiene, que cheque que la cantidad del articulo no sea igual
        if (user.existenciaArticuloCarrito(articulo.getIdArticulo())) {
            int idArregloArticulo = user.encontrarArticuloCarrito(articulo.getIdArticulo());
            alerta.setTitle("Confirmación");
            alerta.setHeaderText("¿Está seguro que actualizar la cantidad del articulo en el carrito?");

            alerta.getButtonTypes().setAll(btnRespuestaSi, btnRespuestaNo);

            if (user.getCantidadArticuloCarrito(idArregloArticulo) != cantidadSeleccionada) {

                // Obtener la respuesta del usuario
                alerta.showAndWait().ifPresent(response -> {
                    if (response == btnRespuestaSi) {

                        mandarNotificacionUsuario(1, "Actualizacion", "Se ha actualizado la cantidad seleccionada en el carrito");

                        // Se asigna la nueva cantidad del articulo al carrito dependiendo del tipo de usuario
                        if (tipoUsuario.equalsIgnoreCase("Cliente")) {
                            cliente.setCantidadArticuloCarrito(idArregloArticulo, cantidadSeleccionada);
                        } else {
                            admin.setCantidadArticuloCarrito(idArregloArticulo, cantidadSeleccionada);
                        }

                    } else if (response == btnRespuestaNo) {
                    }
                });

            } else {
                mandarNotificacionUsuario(1, "Informacion", "Usted ya tiene asignado al carrito este articulo");
            }

        } else {

            // Obtener la respuesta del usuario
            alerta.showAndWait().ifPresent(response -> {
                if (response == btnRespuestaSi) {

                    // Se asigna el articulo al carrito dependiendo del tipo de usuario
                    if (tipoUsuario.equalsIgnoreCase("Cliente")) {
                        cliente.agregarArticuloCarrito(articulo.getIdArticulo(), cantidadSeleccionada);
                    } else {
                        admin.agregarArticuloCarrito(articulo.getIdArticulo(), cantidadSeleccionada);
                    }

                } else if (response == btnRespuestaNo) {
                }
            });

        }

    }

    @FXML
    private void clickRegresarMenu(ActionEvent event) {
        menuPrincipal.show();
        this.stage.close();
    }

    @FXML
    private void clickBajarCantidadPiezas(ActionEvent event) {
        int cantidad = Integer.parseInt(this.textCantidadPiezasArticulos.getText());
        cantidad--;
        this.textCantidadPiezasArticulos.setText(String.valueOf(cantidad));
        verificarCantidadArticulos();
    }

    @FXML
    private void clickSubirCantidadPiezas(ActionEvent event) {
        int cantidad = Integer.parseInt(this.textCantidadPiezasArticulos.getText());
        cantidad++;
        this.textCantidadPiezasArticulos.setText(String.valueOf(cantidad));
        verificarCantidadArticulos();
    }

    // Se le asignan estos valores al controller cuando es cambiado a esta pantalla
    public void init(Stage stage, MenuPrincipalController menuPrincipal, Articulo articulo, Cliente cliente) {
        this.tipoUsuario = cliente.getTipoUsuario();
        this.articulo = articulo;
        this.cliente = cliente;
        this.menuPrincipal = menuPrincipal;
        this.stage = stage;
        construirPantallaArticulo();
        System.out.println("Posicion del articulo en el arreglo de articulos: " + articulo.getIdArticulo());
        System.out.println("Dinero cliente: $" + cliente.getCantidadDinero() + "\n");
    }

    public void init(Stage stage, MenuPrincipalController menuPrincipal, Articulo articulo, Administrador admin) {
        this.tipoUsuario = admin.getTipoUsuario();
        this.articulo = articulo;
        this.admin = admin;
        this.menuPrincipal = menuPrincipal;
        this.stage = stage;
        construirPantallaArticulo();
        System.out.println("Posicion del articulo en el arreglo de articulos: " + articulo.getIdArticulo());
        System.out.println("Dinero admin: $" + admin.getCantidadDinero() + "\n");
    }

    // Muestra la ventana cuando viene de pantallas mas adelante
    public void show() {
        this.stage.show();
    }

    // Este metodo ayuda a construirla la pantalla con los datos del articulo
    public void construirPantallaArticulo() {
        
        double precio1, precio2;
        
        // Se le asigna la imagen a la pantalla
        Image image = new Image(getClass().getResourceAsStream(articulo.getRutaImagen()));
        this.imgArticulo.setImage(image);

        //Se le asignan sus demas datos
        this.txtFechaArticulo.setText(articulo.getFecha());
        this.textNombreArticulo.setText(articulo.getNombreArticulo());
        this.textPrecioArticulo.setText("$" + articulo.getPrecio());
        this.textDescripcion.setText(articulo.getDescripcion());
        
        Usuario usuario = convertirUsuario();
        
        if(usuario.getCantidadDescuento() > 0){
            precio1 =  articulo.getPrecio() * ((100 - usuario.getCantidadDescuento()) / 100);
            precio2 = articulo.getPrecio();
            
            this.textPrecioArticulo.setText("$" + precio1);
            this.textPrecioAnterior.setVisible(true);
            this.textPrecioAnterior.setText("$" + precio2);
            
            // Crea el mensaje con los descuentos aplicados al usuario
            if(usuario.getTipoUsuario().equalsIgnoreCase("Cliente")){
                this.textDescuentosDisponibles.setText(cliente.mensajeDescuentosDisponibles());
            }
            else{
                this.textDescuentosDisponibles.setText(admin.mensajeDescuentosDisponibles());
            }
            this.textDescuentosDisponibles.setVisible(true);
        }
        else{
            precio1 = articulo.getPrecio();
            
            this.textPrecioArticulo.setText("$" + precio1);
            this.textPrecioAnterior.setVisible(false);
            this.textDescuentosDisponibles.setVisible(false);
        }

        // Se le asignan valores dependiendo la cantidad de articulos disponibles
        if (articulo.getUnidadesDisponibles() > 0) {
            this.textUnidadesDisponibles.setText("Unidades disponibles: " + articulo.getUnidadesDisponibles());
            this.textCantidadPiezasArticulos.setText("1");
        } else {
            this.textUnidadesDisponibles.setText("Sin unidades disponibles");
            this.textCantidadPiezasArticulos.setText("0");
        }
        verificarCantidadArticulos();

    }

    // Le manda alentas de informacion al usuario
    public void mandarNotificacionUsuario(int tipoMsj, String titulo, String msj) {
        Alert alerta2 = null;

        if (tipoMsj == 1) {
            alerta2 = new Alert(Alert.AlertType.INFORMATION);
        } else if (tipoMsj == 2) {
            alerta2 = new Alert(Alert.AlertType.WARNING);
        } else {
            System.out.println("Error al seleccionar el tipo de advertencia");
        }

        alerta2.setTitle(titulo);
        alerta2.setHeaderText(msj);
        //alert.setContentText(null);
        alerta2.showAndWait();

    }

    // Verifica que la cantidad dentro del cuadro de texto sea correcta y deshabilita y habilita los botones de control de cantidad
    public void verificarCantidadArticulos() {

        int cantidad = Integer.parseInt(this.textCantidadPiezasArticulos.getText());

        if (articulo.getUnidadesDisponibles() > 1) {
            
            this.btnComprarArticulo.setDisable(false);
            this.btnAgregarCarrito.setDisable(false);
            this.textCantidadPiezasArticulos.setDisable(false);
            if (cantidad == 1) {
                this.btnBajarCantidadPiezas.setDisable(true);
                this.btnSubirCantidadPiezas.setDisable(false);
            } else if (cantidad == articulo.getUnidadesDisponibles()) {
                this.btnBajarCantidadPiezas.setDisable(false);
                this.btnSubirCantidadPiezas.setDisable(true);
            } else {
                this.btnBajarCantidadPiezas.setDisable(false);
                this.btnSubirCantidadPiezas.setDisable(false);
            }
            
        } 
        else {
            
            this.btnBajarCantidadPiezas.setDisable(true);
            this.btnSubirCantidadPiezas.setDisable(true);
            if (articulo.getUnidadesDisponibles() == 0) {
                this.textCantidadPiezasArticulos.setDisable(true);
                this.btnComprarArticulo.setDisable(true);
                this.btnAgregarCarrito.setDisable(true);
            }
            
        }

    }
    
    // Convierte a usuario los objetos de cliente y de administrador
    public Usuario convertirUsuario(){

        Usuario usuario;
        
        if (cliente != null) {
            usuario = cliente;
        } else {
            usuario = admin;
        }
        
        return usuario;
    }

}
