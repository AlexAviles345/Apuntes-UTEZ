/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package controlador;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import modelo.*;

/**
 * FXML Controller class
 *
 *
 */
public class CarritoComprasController implements Initializable {

    private Administrador admin = null;
    private Cliente cliente = null;
    private Articulo[] articulos = null;
    private String tipoUsuario = "";
    private int idUsuario; // Posicion del usuario dentro del arreglo de clientes o administradores

    private MenuPrincipalController menu;
    private Stage stage;

    private HBox hboxArticulosEnCarritoRepuesto; // Sirve para guardar al inicio el contenido del gbox

    @FXML
    private Button btnRegresarMenu;
    @FXML
    private HBox hboxArticulosEnCarrito;
    @FXML
    private Button btnComprarArticulos;
    @FXML
    private Button btnVaciarCarrito;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
        hboxArticulosEnCarritoRepuesto = hboxArticulosEnCarrito;
    }

    @FXML
    private void clickRegresarMenu(ActionEvent event) {
        if (admin != null) {
            menu.show(admin);
        } else {
            menu.show(cliente);
        }
        this.stage.close();
    }

    @FXML
    private void clickComprarArticulos(ActionEvent event) throws IOException {
        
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

        /*
        Al controlador cargado de la clase ComprarArticulosController, se le manda el stage creado aqui
        y se le manda el controlador del carrito de compras
         */
        if(tipoUsuario.equalsIgnoreCase("Cliente"))
        {
            controller.init(stage, this, menu, articulos, cliente);
        }
        else{
            controller.init(stage, this, menu, articulos, admin);
        }

        stage.show(); // Se muestra la escena creada del menu´principal
        this.stage.close(); //Se cierra la escena de inicio de sesión

        
    }

    @FXML
    private void clickVaciarCarrito(ActionEvent event) {  
        Alert alerta = new Alert(Alert.AlertType.CONFIRMATION);
        alerta.setTitle("Confirmación");
        alerta.setHeaderText("¿Está seguro que desea vaciar el carrito?");

        ButtonType btnRespuestaSi = new ButtonType("Sí");
        ButtonType btnRespuestaNo = new ButtonType("No");

        alerta.getButtonTypes().setAll(btnRespuestaSi, btnRespuestaNo);
 
        
        // Obtener la respuesta del usuario
            alerta.showAndWait().ifPresent(response -> {
                if (response == btnRespuestaSi) {

                    // Se reinicia el arreglo del carrito
                    if(tipoUsuario.equalsIgnoreCase("Cliente")){
                        cliente.vaciarCarritoCompras();
                    }
                    else{
                        admin.vaciarCarritoCompras();
                    }
                    construirPantallaCarrito();

                } else if (response == btnRespuestaNo) {
                }
            });
        
    }

    // Inicializar la ventana cuando el usuario es un admin
    public void init(Stage stage, MenuPrincipalController menu, Articulo[] articulos, Administrador admin) {
        this.tipoUsuario = admin.getTipoUsuario();
        this.menu = menu;
        this.articulos = articulos;
        this.admin = admin;
        this.stage = stage;
        construirPantallaCarrito();
        System.out.println("Tamaño arreglo carrito: " + admin.getTamañoCarrito() + "\n");
    }

    // Inicializar la ventana cuando el usuario es un cliente
    public void init(Stage stage, MenuPrincipalController menu, Articulo[] articulos, Cliente cliente) {
        this.tipoUsuario = cliente.getTipoUsuario();
        this.menu = menu;
        this.articulos = articulos;
        this.cliente = cliente;
        this.stage = stage;
        construirPantallaCarrito();
    }

    // Muestra la ventana cuando viene de pantallas mas adelante
    public void show() {
        this.stage.show();
    }
    
    public void construirPantallaCarrito() {
        int alturaElementos = 100;

        Usuario user;
        if (cliente != null) {
            user = cliente;
        } else {
            user = admin;
        }

        // If encaso de que no exista ningun articulo en el carrito
        if ( user.getTamañoCarrito() > 0 ) {
            
            //Prepara los elementos para mostrar informacion
            this.btnComprarArticulos.setVisible(true);
            this.btnVaciarCarrito.setVisible(true);
            this.hboxArticulosEnCarrito.getChildren().clear();
            hboxArticulosEnCarrito.setAlignment(Pos.TOP_LEFT);

            //Se crea el hbox que contendra las imagenes
            VBox boxImagenes = new VBox();
            boxImagenes.setSpacing(15);
            this.hboxArticulosEnCarrito.getChildren().add(boxImagenes);

            //Se crea el hbox que contendra los titulos
            VBox boxNombreArticulos = new VBox();
            boxNombreArticulos.setSpacing(15);
            this.hboxArticulosEnCarrito.getChildren().add(boxNombreArticulos);

            //Se crea el hbox que contendra los botones
            VBox boxBotonesArticulos = new VBox();
            boxBotonesArticulos.setSpacing(15);
            this.hboxArticulosEnCarrito.getChildren().add(boxBotonesArticulos);

            for (int i = 0; i < user.getTamañoCarrito(); i++) { // Se llena el vbox de las imagenes de los articulos

                // Se crea la imagen del articulo
                VBox vbox = new VBox();
                boxImagenes.getChildren().add(vbox);
                ImageView imagenArticulo = new ImageView(articulos[user.getIdArticuloCarrito(i)].getRutaImagen());
                imagenArticulo.setFitWidth(alturaElementos);
                imagenArticulo.setFitHeight(alturaElementos);
                imagenArticulo.setPreserveRatio(true);
                vbox.getChildren().add(imagenArticulo);

                // Se crea el titulo del articulo
                VBox vbox2 = new VBox();
                vbox2.setSpacing(5);
                boxNombreArticulos.getChildren().add(vbox2);
                vbox2.setAlignment(Pos.CENTER_LEFT);
                vbox2.setPadding(new Insets(1));
                vbox2.setPrefHeight(imagenArticulo.getFitWidth());
                Text text = new Text(Articulo.recortarCadenaTitulo(articulos[user.getIdArticuloCarrito(i)].getNombreArticulo(), 50));
                text.setFont(new Font("Arial", 17));
                Text text2 = new Text("Cantidad: " + user.getCantidadArticuloCarrito(i));
                text.setFont(new Font("Arial", 13));
                vbox2.getChildren().add(text);
                vbox2.getChildren().add(text2);

                // Se crea los botones del articulo
                VBox vbox3 = new VBox();
                boxBotonesArticulos.getChildren().add(vbox3);
                vbox3.setAlignment(Pos.CENTER_LEFT);
                vbox3.setPadding(new Insets(5));
                vbox3.setPrefHeight(imagenArticulo.getFitWidth());
                Button btnEliminarArticulo = new Button("Quitar de la lista");
                btnEliminarArticulo.setId(user.getIdArticuloCarrito(i) + ""); // Se le asigna un id al boton para saber que artuclo borrar
                vbox3.getChildren().add(btnEliminarArticulo);
                btnEliminarArticulo.setOnAction(evento -> {
                    System.out.println("Id del boton: " + btnEliminarArticulo.getId());
                    eliminarArticuloCarrito(Integer.parseInt(btnEliminarArticulo.getId()));
                });
            }
        } 
        else {
            //Prepara los elementos para mostrar informacion
            this.btnComprarArticulos.setVisible(false);
            this.btnVaciarCarrito.setVisible(false);
            this.hboxArticulosEnCarrito.getChildren().clear();
            hboxArticulosEnCarrito.setAlignment(Pos.CENTER);
            
            Text text = new Text("Actualmente no hay articulos en el carrito");
            text.setFont(new Font("Arial", 25));
            this.hboxArticulosEnCarrito.getChildren().add(text);
        }

    }

    public void eliminarArticuloCarrito(int idArticulo) {
        if (tipoUsuario.equalsIgnoreCase("Cliente")) {
            cliente.eliminarArticuloCarrito(idArticulo);
        } else {
            admin.eliminarArticuloCarrito(idArticulo);
        }
        this.hboxArticulosEnCarrito.getChildren().clear();
        construirPantallaCarrito();
    }
}
