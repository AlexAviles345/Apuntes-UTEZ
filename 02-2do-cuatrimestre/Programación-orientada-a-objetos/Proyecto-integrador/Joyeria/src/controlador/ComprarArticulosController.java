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
import javafx.scene.control.CheckBox;
import javafx.scene.input.MouseEvent;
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
public class ComprarArticulosController implements Initializable {

    private Administrador admin = null;
    private Cliente cliente = null;
    private Articulo articulo = null; //En esta clase se inicializa el arreglo articulos
    private Articulo[] articulos = null;
    private String tipoUsuario = "";
    private int idUsuario; // Posicion del usuario dentro del arreglo de clientes o administradores

    //Pantallas con las que conecta
    private CarritoComprasController carrito;
    private MenuPrincipalController menu;
    private InformacionArticuloController infoArticulo;
    private Stage stage;

    private double totalCompra; // El total a pagar por todos los articulos

    @FXML
    private Button btnRegresar;
    @FXML
    private VBox vboxProducto;
    @FXML
    private VBox vboxPrecio;
    @FXML
    private VBox vboxCantidad;
    @FXML
    private VBox vboxTotal;
    @FXML
    private Text textTotalCompra;
    @FXML
    private Text textTitularCompra;
    @FXML
    private Text textDomicilio;
    @FXML
    private CheckBox checkAceptarTerminos;
    @FXML
    private Button btnComprarArticulos;
    @FXML
    private Text btnTerminosCondiciones;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }

    @FXML
    private void clickRegresar(ActionEvent event) {
        if (infoArticulo != null) {
            infoArticulo.show();
            this.stage.close();
        } else if (carrito != null) {
            carrito.show();
            this.stage.close();
        }
    }

    @FXML
    private void aceptarTerminos(ActionEvent event) {
        if (this.checkAceptarTerminos.isSelected()) {
            this.btnComprarArticulos.setDisable(false);
        } else {
            this.btnComprarArticulos.setDisable(true);
        }
    }

    @FXML
    private void comprarArticulos(ActionEvent event) throws IOException {
        Alert alerta = null;

        Usuario usuario = null;
        if (admin != null) {
            usuario = admin;
        } else {
            usuario = cliente;
        }
        tipoUsuario = usuario.getTipoUsuario();

        // Determina si el usuario tiene dinero o no
        if (usuario.getCantidadDinero() >= totalCompra) {

            //Mensaje de confirmacion para el usuario
            alerta = new Alert(Alert.AlertType.INFORMATION);
            alerta.setTitle("Exito");
            alerta.setHeaderText("Compra realizada exitosamente");
            //alert.setContentText(null);
            alerta.showAndWait();

            // En caso de que el usuario haya venido desde el menu
            if (infoArticulo != null) {
                // Se resta la cantidad de unidades disponibles al articulo
                articulo.setUnidadesDisponibles(articulo.getUnidadesDisponibles() - articulo.getCantidadAComprar());

                //Manda los nuevos objetos de los usuarios al menu
                if (usuario.getTipoUsuario().equalsIgnoreCase("Cliente")) {
                    cliente.setCantidadDinero(cliente.getCantidadDinero() - totalCompra);
                    cliente.agregarDineroGastado(totalCompra);
                    cliente.calcularDescuento();
                    menu.show(articulo, cliente);
                    this.stage.close();
                } else {
                    admin.setCantidadDinero(admin.getCantidadDinero() - totalCompra);
                    admin.agregarDineroGastado(totalCompra);
                    admin.calcularDescuento();
                    menu.show(articulo, admin);
                    this.stage.close();
                }
            } else if (carrito != null) {
                // Primer for para restarle la cantidad por articulos a cada articulo del arreglo de articulos
                int id, cantidad;
                for (int i = 0; i < usuario.getTamañoCarrito(); i++) {
                    id = usuario.getIdArticuloCarrito(i);
                    cantidad = usuario.getCantidadArticuloCarrito(i);
                    articulos[id].setUnidadesDisponibles(articulos[id].getUnidadesDisponibles() - cantidad);
                }

                if (usuario.getTipoUsuario().equalsIgnoreCase("Cliente")) {
                    cliente.setCantidadDinero(cliente.getCantidadDinero() - totalCompra);
                    cliente.agregarDineroGastado(totalCompra);
                    cliente.calcularDescuento();
                    cliente.vaciarCarritoCompras();
                    menu.show(articulos, cliente);
                    this.stage.close();
                } else {
                    admin.setCantidadDinero(admin.getCantidadDinero() - totalCompra);
                    admin.agregarDineroGastado(totalCompra);
                    admin.calcularDescuento();
                    admin.vaciarCarritoCompras();
                    menu.show(articulos, admin);
                    this.stage.close();
                }

            }

        } else {

            //Mensaje de de error en el saldo disponible para el usuario
            alerta = new Alert(Alert.AlertType.WARNING);
            alerta.setTitle("Falló");
            alerta.setHeaderText("Usted no cuenta con los fondos suficientes");
            //alert.setContentText(null);
            alerta.showAndWait();

            if (infoArticulo != null) {
                infoArticulo.show();
                this.stage.close();
            } else if (carrito != null) {
            }

        }

    }
    
    @FXML
    private void clickTerminosCondiciones(MouseEvent event) throws IOException {
        // Cargar el archivo FXML de la ventana de terminos y condiciones
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/vista/TerminosCondicionesFXML.fxml"));
        // se crea el root y se le asigna el loader
        Parent root = loader.load();

        Scene scene = new Scene(root);  // Se crea la escena

        // Se crea el stage y se le asigna una escena
        Stage stage = new Stage();
        stage.setScene(scene);
        stage.setTitle("Administrar perfil"); //Se le pone un titulo

        TerminosCondicionesController controller = loader.getController(); //Obtiene el controlador de terminos y condiciones

        /*
        Al controlador cargado de la clase de terminos y condiciones, se le manda el stage creado aqui
        y se le manda el controlador de la ventana de comprar articulos
         */
        controller.init(stage, this, "ComprarArticulos");

        stage.show(); // Se muestra la escena creada de modificar datos
        this.stage.close(); //Se cierra esta ventana
    }

    // Inicializar la ventana cuando solo se va a comprar un articulo en especifico
    public void init(Stage stage, InformacionArticuloController infoArticulo, MenuPrincipalController menu, Articulo articulo, Administrador admin) {
        this.tipoUsuario = admin.getTipoUsuario();
        this.menu = menu;
        this.articulo = articulo;
        this.admin = admin;
        this.infoArticulo = infoArticulo;
        this.stage = stage;
        construirPantallaCompraArticulo();
    }

    public void init(Stage stage, InformacionArticuloController infoArticulo, MenuPrincipalController menu, Articulo articulo, Cliente cliente) {
        this.tipoUsuario = cliente.getTipoUsuario();
        this.menu = menu;
        this.articulo = articulo;
        this.cliente = cliente;
        this.infoArticulo = infoArticulo;
        this.stage = stage;
        construirPantallaCompraArticulo();
    }

    // Inicializar la ventana cuando solo se va a comprar todo el contenido del carrito
    public void init(Stage stage, CarritoComprasController carrito, MenuPrincipalController menu, Articulo[] articulos, Administrador admin) {
        this.tipoUsuario = admin.getTipoUsuario();
        this.menu = menu;
        this.articulos = articulos;
        this.admin = admin;
        this.carrito = carrito;
        this.stage = stage;
        construirPantallaCompraArticulo();
    }

    // Muestra la ventana cuando viene de las pantalla de terminos y condiciones
    public void show() {
        this.stage.show();
    }
    
    public void init(Stage stage, CarritoComprasController carrito, MenuPrincipalController menu, Articulo[] articulos, Cliente cliente) {
        this.tipoUsuario = cliente.getTipoUsuario();
        this.menu = menu;
        this.articulos = articulos;
        this.cliente = cliente;
        this.carrito = carrito;
        this.stage = stage;
        construirPantallaCompraArticulo();
    }

    // Construye la pantalla entera en base a los articulos recibidos
    public void construirPantallaCompraArticulo() {
        String nombreArticulo = "";
        double precio = 0, precioFinal = 0; //Precio final es el precio a pagar por cada articulo con respecto a la cantidad solicitada
        int cantidad = 0;

        Usuario usuario = null;
        if (admin != null) {
            usuario = admin;
        } else {
            usuario = cliente;
        }

        // En caso de que el usuario haya venido desde el menu
        if (infoArticulo != null) {

            nombreArticulo = Articulo.recortarCadenaTitulo(articulo.getNombreArticulo(), 30);
            if (usuario.getCantidadDescuento() > 0) {
                precio = articulo.getPrecio() * ((100 - usuario.getCantidadDescuento()) / 100);
            } else {
                precio = articulo.getPrecio();
            }
            cantidad = articulo.getCantidadAComprar();
            precioFinal = precio * cantidad;
            totalCompra = precioFinal;

            // Mesaje en apartado de los datos del articulo
            asignarLineaArticulo(nombreArticulo, precio, cantidad, precioFinal);

        } else if (carrito != null) {

            int idArticulo; // Este id correspondera a la posicion del articulo dentro del arreglo del carrito

            for (int i = 0; i < usuario.getTamañoCarrito(); i++) {
                idArticulo = usuario.getIdArticuloCarrito(i);

                nombreArticulo = Articulo.recortarCadenaTitulo(articulos[idArticulo].getNombreArticulo(), 30);
                if (usuario.getCantidadDescuento() > 0) {
                    precio = articulos[idArticulo].getPrecio() * ((100 - usuario.getCantidadDescuento()) / 100);
                } else {
                    precio = articulos[idArticulo].getPrecio();
                }

                cantidad = usuario.getCantidadArticuloCarrito(i);
                precioFinal = precio * cantidad;
                totalCompra += precioFinal;

                // Mesaje en apartado de los datos del articulo
                asignarLineaArticulo(nombreArticulo, precio, cantidad, precioFinal);
            }
        }

        // Poner los datos de compra del usuario
        this.textTotalCompra.setText("Total de la compra: $" + totalCompra);
        this.textTitularCompra.setText("Producto a nombre de: " + usuario.getNombreCompleto());
        this.textDomicilio.setText("Domicilio: " + usuario.getDireccion());
    }

    // Se encarga de asignar a cada linea del la lista del scrollpane un articulo con su informacion
    public void asignarLineaArticulo(String nombreProducto, double precio, int cantidadArticulos, double cantidadxPrecio) {

        int tamañoL = 15;

        // Mesaje en apartado del nombre del articulo
        Text text = new Text(nombreProducto);
        text.setFont(Font.font("Arial", tamañoL));
        this.vboxProducto.getChildren().add(text);

        // Mensaje en apartado del precio
        Text text2 = new Text("$" + precio);
        text2.setFont(Font.font("Arial", tamañoL));
        this.vboxPrecio.getChildren().add(text2);

        // Mensaje en apartado de la cantidad de articulos
        Text text3 = new Text(cantidadArticulos + "");
        text3.setFont(Font.font("Arial", tamañoL));
        this.vboxCantidad.getChildren().add(text3);

        // Mensaje en apartado de la cantidad de articulos
        Text text4 = new Text("$" + cantidadxPrecio);
        text4.setFont(Font.font("Arial", tamañoL));
        this.vboxTotal.getChildren().add(text4);
    }

}
