/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package controlador;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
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
import javafx.scene.control.Menu;
import javafx.scene.control.MenuItem;
import javafx.scene.control.Pagination;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import modelo.*;

/**
 * FXML Controller class
 *
 *
 */
public class MenuPrincipalController implements Initializable {

    private Administrador admin = null;
    private Cliente cliente = null;
    private Cliente[] clientes = null;
    private Articulo[] articulos = null; //En esta clase se inicializa el arreglo articulos
    private String tipoUsuario = "";
    private int idUsuario; // Posicion del usuario dentro del arreglo de clientes o administradores

    // Este arreglo guarda la posicion de cada articulo mostrado en la pantalla
    private int[] posArregloArticulosPantalla = new int[9];
    private int paginaActual = 0; //Guarda la pagina actual en la que esta el usuario
    private final int ARTICULOSPORPAGINA = 9; //Guarda 

    /**
     * Initializes the controller class.
     */
    private LoginController loginController;
    private Stage stage;

    @FXML
    private ImageView imgArticulo1;
    @FXML
    private Text txtNombreArticulo1;
    @FXML
    private ImageView imgArticulo4;
    @FXML
    private Text txtNombreArticulo4;
    @FXML
    private ImageView imgArticulo7;
    @FXML
    private Text txtNombreArticulo7;
    @FXML
    private ImageView imgArticulo2;
    @FXML
    private Text txtNombreArticulo2;
    @FXML
    private ImageView imgArticulo3;
    @FXML
    private Text txtNombreArticulo3;
    @FXML
    private ImageView imgArticulo5;
    @FXML
    private Text txtNombreArticulo5;
    @FXML
    private ImageView imgArticulo6;
    @FXML
    private Text txtNombreArticulo6;
    @FXML
    private ImageView imgArticulo8;
    @FXML
    private Text txtNombreArticulo8;
    @FXML
    private ImageView imgArticulo9;
    @FXML
    private Text txtNombreArticulo9;
    @FXML
    private HBox boxArticulo1;
    @FXML
    private HBox boxArticulo4;
    @FXML
    private HBox boxArticulo7;
    @FXML
    private HBox boxArticulo2;
    @FXML
    private HBox boxArticulo3;
    @FXML
    private HBox boxArticulo5;
    @FXML
    private HBox boxArticulo6;
    @FXML
    private HBox boxArticulo8;
    @FXML
    private HBox boxArticulo9;
    @FXML
    private Button btnPaginaIzquierda;
    @FXML
    private Button btnPaginaDerecha;
    @FXML
    private MenuItem btnAbrirCarritoCompras;
    @FXML
    private MenuItem btnAdministrarCuenta;
    @FXML
    private MenuItem btnCerrarSesion;
    @FXML
    private MenuItem btnContacto;
    @FXML
    private MenuItem btnTerminosCondiciones;
    @FXML
    private ImageView btnAdministrarApp;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // Aqui se inicializa la ventana
    }

    @FXML
    private void pulsarArticulo1(MouseEvent event) throws IOException {
        abrirPantallaArticulo(articulos[posArregloArticulosPantalla[0]]);
    }

    @FXML
    private void pulsarArticulo2(MouseEvent event) throws IOException {
        abrirPantallaArticulo(articulos[posArregloArticulosPantalla[1]]);
    }

    @FXML
    private void pulsarArticulo3(MouseEvent event) throws IOException {
        abrirPantallaArticulo(articulos[posArregloArticulosPantalla[2]]);
    }

    @FXML
    private void pulsarArticulo4(MouseEvent event) throws IOException {
        abrirPantallaArticulo(articulos[posArregloArticulosPantalla[3]]);
    }

    @FXML
    private void pulsarArticulo5(MouseEvent event) throws IOException {
        abrirPantallaArticulo(articulos[posArregloArticulosPantalla[4]]);
    }

    @FXML
    private void pulsarArticulo6(MouseEvent event) throws IOException {
        abrirPantallaArticulo(articulos[posArregloArticulosPantalla[5]]);
    }

    @FXML
    private void pulsarArticulo7(MouseEvent event) throws IOException {
        abrirPantallaArticulo(articulos[posArregloArticulosPantalla[6]]);
    }

    @FXML
    private void pulsarArticulo8(MouseEvent event) throws IOException {
        abrirPantallaArticulo(articulos[posArregloArticulosPantalla[7]]);
    }

    @FXML
    private void pulsarArticulo9(MouseEvent event) throws IOException {
        abrirPantallaArticulo(articulos[posArregloArticulosPantalla[8]]);
    }

    @FXML
    private void clickDeslizarIzquierda(ActionEvent event) {
        //Accion cuando se desliza a la izquierda
        paginaActual--;
        calcularArticulosPantalla();
        asignarArticulosPantalla();
        mostrarDeslizarVentanas();
    }

    @FXML
    private void clickDeslizarDerecha(ActionEvent event) {
        //Accion cuando se desliza a la derecha
        paginaActual++;
        calcularArticulosPantalla();
        asignarArticulosPantalla();
        mostrarDeslizarVentanas();
    }
    
    @FXML
    private void clickAbrirCarritoCompras(ActionEvent event) throws IOException {
        abrirPantallaMenu("CarritoCompras", "/vista/CarritoComprasFXML.fxml", "Carrito de compras");
    }

    @FXML
    private void clickAdministrarCuenta(ActionEvent event) throws IOException {
        // Cargar el archivo FXML de la ventana de modificar datos
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/vista/ModificarDatosCuentaFXML.fxml"));
        // se crea el root y se le asigna el loader
        Parent root = loader.load();

        Scene scene = new Scene(root);  // Se crea la escena

        // Se crea el stage y se le asigna una escena
        Stage stage = new Stage();
        stage.setScene(scene);
        stage.setTitle("Administrar perfil"); //Se le pone un titulo

        ModificarDatosCuentaController controller = loader.getController(); //Obtiene el controlador de la ventana de administrar perfil

        /*
        Al controlador cargado de la clase de modificar datos de usuario, se le manda el stage creado aqui
        y se le manda el controlador del Menu principal
         */
        if (tipoUsuario.equals("Cliente")) {
            controller.init(stage, this, cliente);
        } else {
            controller.init(stage, this, admin);
        }

        stage.show(); // Se muestra la escena creada de modificar datos
        this.stage.close(); //Se cierra esta ventana
    }
    
    @FXML
    private void clickContacto(ActionEvent event) throws IOException {
        abrirPantallaMenu("Contacto", "/vista/SoporteFXML.fxml", "Contacto y soporte");
    }

    @FXML
    private void clickTerminosCondiciones(ActionEvent event) throws IOException {
        abrirPantallaMenu("TerminosCondiciones", "/vista/TerminosCondicionesFXML.fxml", "Términos y condiciones");
    }
    
    @FXML
    private void clickCerrarSesion(ActionEvent event) {
        
        // Se crea la alerta
        Alert alerta = new Alert(Alert.AlertType.CONFIRMATION);
        alerta.setTitle("Confirmación");
        alerta.setHeaderText("¿Está seguro que desea cerrar sesión?");

        ButtonType btnRespuestaSi = new ButtonType("Sí");
        ButtonType btnRespuestaNo = new ButtonType("No");
        
        // Se asignan los botones al mensaje de confirmacion
        alerta.getButtonTypes().setAll(btnRespuestaSi, btnRespuestaNo);
        
        // Obtener la respuesta del usuario
            alerta.showAndWait().ifPresent(response -> {
                if (response == btnRespuestaSi) {

                    // Se asigna los nuevos arreglos al login y se muestran
                    if(tipoUsuario.equalsIgnoreCase("Cliente")){
                        loginController.show(articulos, cliente);
                        this.stage.close();
                    }
                    else{
                        loginController.show(articulos, admin, clientes);
                        this.stage.close();
                    }
                    this.stage.close();

                } else if (response == btnRespuestaNo) {
                }
            });
    }

    @FXML
    private void clickAdministrarApp(MouseEvent event) throws IOException {
        abrirPantallaMenu("GestionApp", "/vista/GestionAppFXML.fxml", "Gestionar joyeria");
    }
    
    // Este metodo se ejecuta para abrir la pantalla de un articulo en especifico
    public void abrirPantallaArticulo(Articulo articulo) throws IOException {

        // Cargar el archivo FXML del menu principal
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/vista/InformacionArticuloFXML.fxml"));
        // se crea el root y se le asigna el loader
        Parent root = loader.load();

        Scene scene = new Scene(root);  // Se crea la escena

        // Se crea el stage y se le asigna una escena
        Stage stage = new Stage();
        stage.setScene(scene);
        stage.setTitle("Articulo: " + articulo.getNombreArticulo()); //Se le pone un titulo

        InformacionArticuloController controller = loader.getController(); //Obtiene el controlador de la ventana de articulo

        /*
        Al controlador cargado de la clase InformacionArticuloController, se le manda el stage creado aqui
        y se le manda el controlador del Menu principal
         */
        //stage.show(); // Se muestra la escena creada del InformacionArticuloController
        if (tipoUsuario.equals("Cliente")) {
            controller.init(stage, this, articulo, cliente);
        } else {
            controller.init(stage, this, articulo, admin);
        }

        stage.show(); // Se muestra la escena creada del menu´principal
        this.stage.close(); //Se cierra la escena de inicio de sesión
    }

    
    public void extraerInformacionTxt(){
        // Al momento de iniciar esta ventana se recopilan los datos de los distintos productos de los txt
        String infoProductos = "";
        File rutaArchivo = new File("src/recursos/infoProductos.txt");

        try (BufferedReader docTxt = new BufferedReader(new FileReader(rutaArchivo))) {

            String[] informacionArticulo = null;
            String nombreArticulo, fecha, rutaImagen;
            double precio;
            int unidadesDisponibles;
            int contador = 0;

            String line;
            while ((line = docTxt.readLine()) != null) {

                //En cada linea del documento de texto, cada tipo de informacion se separa por un |
                informacionArticulo = line.split("\\|");
                //Se organiza toda la informacion del txt
                nombreArticulo = informacionArticulo[0];
                precio = Double.parseDouble(informacionArticulo[1]);
                fecha = informacionArticulo[2];
                unidadesDisponibles = Integer.parseInt(informacionArticulo[3]);
                rutaImagen = informacionArticulo[4];

                Articulo articulo = new Articulo(nombreArticulo, contador, precio, fecha, unidadesDisponibles, rutaImagen);
                this.articulos = Articulo.crearArregloArticulos(this.articulos, articulo);
                contador++;
            }

        } catch (IOException e) {
            mandarNotificacionUsuario(2, "Error", "Ha ocurrido un error al leer archivo txt de la informacion de los articulos: \n" + e);
            System.exit(0);
        }

        // Aqui se le asigna la descripcion de los productos por medio del txt descripcionProductos
        String infoProductos2 = "";
        File rutaArchivo2 = new File("src/recursos/descripcionProductos.txt");

        try (BufferedReader docTxt = new BufferedReader(new FileReader(rutaArchivo2))) {

            int contador = 0;
            String line2;

            while ((line2 = docTxt.readLine()) != null) {
                this.articulos[contador].setDescripcion(line2);
                contador++;
            }

        } catch (IOException e) {
            mandarNotificacionUsuario(2, "Error", "Ha ocurrido un error al leer archivo txt de las descripciones de los articulos: \n" + e);
            System.exit(0);
        }

        // Mostrar por primera vez los articulos en la pantalla
        System.out.println("Tamaño del arreglo de articulos: " + articulos.length + "\n");
        calcularArticulosPantalla();
        asignarArticulosPantalla();
        mostrarDeslizarVentanas();
    }
    
    // Este metodo sirve para abrir cualquier pantalla de cualquier boton que tenga el menu
    public void abrirPantallaMenu( String tipoPantalla, String recurso, String tituloPantalla ) throws IOException {

        // Cargar el archivo FXML del menu principal
        FXMLLoader loader = new FXMLLoader(getClass().getResource(recurso));
        // se crea el root y se le asigna el loader
        Parent root = loader.load();

        Scene scene = new Scene(root);  // Se crea la escena

        // Se crea el stage y se le asigna una escena
        Stage stage = new Stage();
        stage.setScene(scene);
        stage.setTitle(tituloPantalla); //Se le pone un titulo

        // Abrir una pantalla dependiendo el tipo de pantalla
        if (tipoPantalla.equalsIgnoreCase("CarritoCompras")) {
            
            CarritoComprasController controller = loader.getController(); //Obtiene el controlador de la ventana del carrito
            
            if (tipoUsuario.equals("Cliente")) {
                controller.init(stage, this, articulos, cliente);
            } else {
                controller.init(stage, this, articulos, admin);
            }
            
        } 
        else if(tipoPantalla.equalsIgnoreCase("GestionApp")){
            GestionAppController controller = loader.getController();
            controller.init(stage, this, articulos, clientes, admin);
        }
        else if (tipoPantalla.equalsIgnoreCase("Contacto")) {
            SoporteController controller = loader.getController();
            controller.init(stage, this );
        } 
        else if(tipoPantalla.equalsIgnoreCase("TerminosCondiciones")){
            TerminosCondicionesController controller = loader.getController();
            controller.init(stage, this , "Menu");
        }
        else {
            System.out.println("Error al abrir alguna pantalla");
        }
        
        stage.show(); // Se muestra la escena creada del menu´principal
        this.stage.close(); //Se cierra la escena de inicio de sesión
    }

    // Se le asignan estos valores al controller cuando es cambiado a esta pantalla
    public void init(Stage stage, LoginController loginController, Articulo[] articulos, Cliente cliente, int idUsuario) {
        this.tipoUsuario = cliente.getTipoUsuario();
        this.cliente = cliente;
        this.loginController = loginController;
        this.idUsuario = idUsuario;
        // si el arreglo de articulos esta vacio, se mostraran los datos del txt o no
        if( articulos != null ){
            this.articulos = articulos;
            System.out.println("Tamaño del arreglo de articulos: " + articulos.length + "\n");
            calcularArticulosPantalla();
            asignarArticulosPantalla();
            mostrarDeslizarVentanas();
        }
        else{
            extraerInformacionTxt();
        }
        this.stage = stage;
    }

    public void init(Stage stage, LoginController loginController, Articulo[] articulos, Cliente[] clientes, Administrador admin, int idUsuario) {
        this.admin = admin;
        this.tipoUsuario = admin.getTipoUsuario();
        this.clientes = clientes;
        this.loginController = loginController;
        this.idUsuario = idUsuario;
        // si el arreglo de articulos esta vacio, se mostraran los datos del txt o no
        if( articulos != null ){
            this.articulos = articulos;
            System.out.println("Tamaño del arreglo de articulos: " + articulos.length + "\n");
            calcularArticulosPantalla();
            asignarArticulosPantalla();
            mostrarDeslizarVentanas();
        }
        else{
            extraerInformacionTxt();
        }
        this.stage = stage;
    }
    

    // Muestra la ventana cuando viene de pantallas mas adelante y le dan click al boton regresar
    public void show() {
        this.stage.show();
    }
    
    // Muestra la ventana cuando viene de pantallas donde no se compran articulos
    public void show( Administrador admin ) {
        this.admin = admin;
        this.stage.show();
    }
    
    // Muestra la ventana cuando viene de pantallas donde no se compran articulos
    public void show( Cliente cliente ) {
        this.cliente = cliente;
        this.stage.show();
    }

    // Muestra la ventana cuando viene de la pantalla de comprar articulo y el tipo de usuario es administrador
    public void show(Articulo articulo, Administrador admin) {
        this.articulos[articulo.getIdArticulo()] = articulo;
        this.admin = admin;
        
        int idArticuloModificar = this.admin.encontrarArticuloCarrito(articulo.getIdArticulo());
        if( this.admin.existenciaArticuloCarrito(idArticuloModificar) ){
            this.admin.actualizarArticulosCarrito(idArticuloModificar, articulo.getUnidadesDisponibles());
        }
        this.stage.show();
    }

    // Muestra la ventana cuando viene de la pantalla de comprar articulo y el tipo de usuario es cliente
    public void show(Articulo articulo, Cliente cliente) {
        this.articulos[articulo.getIdArticulo()] = articulo;
        this.cliente = cliente;
        
        int idArticuloModificar = this.cliente.encontrarArticuloCarrito(articulo.getIdArticulo());
        if( this.cliente.existenciaArticuloCarrito(idArticuloModificar) ){
            this.cliente.actualizarArticulosCarrito(idArticuloModificar, articulo.getUnidadesDisponibles());
        }
        this.stage.show();
    }
    
    // Muestra la ventana cuando viene de la pantalla de comprar articulo, que vino del carrito y el tipo de usuario es administrador
    public void show(Articulo[] articulos, Administrador admin) {
        this.articulos = articulos;
        this.admin = admin;
        this.stage.show();
    }

    // Muestra la ventana cuando viene de la pantalla de comprar articulo, que vino del carrito y el tipo de usuario es cliente
    public void show(Articulo[] articulos, Cliente cliente) {
        this.articulos = articulos;
        this.cliente = cliente;
        this.stage.show();
    }

    // Muestra la ventana cuando viene de la pantalla de administrar la joyeria
    public void show(Articulo[] articulos, Cliente[] clientes, Administrador admin) {
        this.articulos = articulos;
        this.clientes = clientes;
        this.admin = admin;
        calcularArticulosPantalla();
        asignarArticulosPantalla();
        mostrarDeslizarVentanas();
        this.stage.show();
    }
    
    // Asigna las posiciones del arreglo de articulos, dentro de otro arreglo para saber que articulos se mostraran en la pantalla 
    public void calcularArticulosPantalla() {
        String cadenaPosiciones = "";
        int posicionArreglo = paginaActual * 9;

        //Se guardan las posiciones del los articulos que se muestran en la pantalla actual
        for (int i = 0; i < posArregloArticulosPantalla.length; i++) {
            if (posicionArreglo < articulos.length) {
                posArregloArticulosPantalla[i] = posicionArreglo;
                cadenaPosiciones += posicionArreglo + ", ";
            } else {
                posArregloArticulosPantalla[i] = -1;
            }
            posicionArreglo++;
        }

        //Muestra datos utiles en consola
        System.out.println("Pagina actual: " + paginaActual);
        System.out.println("Posiciones del arreglo articulos mostradas en pantalla: " + cadenaPosiciones + "\n");

    }

    // Le asigna informacion e imagen a cada espacio de articulo y oculta los botones que no tengan articulo
    public void asignarArticulosPantalla() {
        
        // Se encarga de ocultar el boton de administrar la joyeria si el usuario no es admin
        if(tipoUsuario.equalsIgnoreCase("Cliente")){
            this.btnAdministrarApp.setVisible(false);
        }
        else{
            this.btnAdministrarApp.setVisible(true);
        }
        
        try {
            // Primer articulo
            int posicionArreglo = paginaActual * ARTICULOSPORPAGINA; //Posicion en el arreglo general de articulos
            if (posicionArreglo < articulos.length) {
                this.boxArticulo1.setVisible(true);
                this.txtNombreArticulo1.setText(Articulo.recortarCadenaTitulo(articulos[posicionArreglo].getNombreArticulo(), 35));

                Image image = new Image(getClass().getResourceAsStream(articulos[posicionArreglo].getRutaImagen()));
                imgArticulo1.setImage(image);
            } else {
                this.boxArticulo1.setVisible(false);
            }

            // Segundo articulo
            posicionArreglo++;
            if (posicionArreglo < articulos.length) {
                this.boxArticulo2.setVisible(true);
                this.txtNombreArticulo2.setText(Articulo.recortarCadenaTitulo(articulos[posicionArreglo].getNombreArticulo(), 35));

                Image image = new Image(getClass().getResourceAsStream(articulos[posicionArreglo].getRutaImagen()));
                imgArticulo2.setImage(image);
            } else {
                this.boxArticulo2.setVisible(false);
            }

            // Tercer articulo
            posicionArreglo++;
            if (posicionArreglo < articulos.length) {
                this.boxArticulo3.setVisible(true);
                this.txtNombreArticulo3.setText(Articulo.recortarCadenaTitulo(articulos[posicionArreglo].getNombreArticulo(), 35));

                Image image = new Image(getClass().getResourceAsStream(articulos[posicionArreglo].getRutaImagen()));
                imgArticulo3.setImage(image);
            } else {
                this.boxArticulo3.setVisible(false);
            }

            // Cuarto articulo
            posicionArreglo++;
            if (posicionArreglo < articulos.length) {
                this.boxArticulo4.setVisible(true);
                this.txtNombreArticulo4.setText(Articulo.recortarCadenaTitulo(articulos[posicionArreglo].getNombreArticulo(), 35));

                Image image = new Image(getClass().getResourceAsStream(articulos[posicionArreglo].getRutaImagen()));
                imgArticulo4.setImage(image);
            } else {
                this.boxArticulo4.setVisible(false);
            }

            // Quinto articulo
            posicionArreglo++;
            if (posicionArreglo < articulos.length) {
                this.boxArticulo5.setVisible(true);
                this.txtNombreArticulo5.setText(Articulo.recortarCadenaTitulo(articulos[posicionArreglo].getNombreArticulo(), 35));

                Image image = new Image(getClass().getResourceAsStream(articulos[posicionArreglo].getRutaImagen()));
                imgArticulo5.setImage(image);
            } else {
                this.boxArticulo5.setVisible(false);
            }

            // Sexto articulo
            posicionArreglo++;
            if (posicionArreglo < articulos.length) {
                this.boxArticulo6.setVisible(true);
                this.txtNombreArticulo6.setText(Articulo.recortarCadenaTitulo(articulos[posicionArreglo].getNombreArticulo(), 35));

                Image image = new Image(getClass().getResourceAsStream(articulos[posicionArreglo].getRutaImagen()));
                imgArticulo6.setImage(image);
            } else {
                this.boxArticulo6.setVisible(false);
            }

            // Septimo articulo
            posicionArreglo++;
            if (posicionArreglo < articulos.length) {
                this.boxArticulo7.setVisible(true);
                this.txtNombreArticulo7.setText(Articulo.recortarCadenaTitulo(articulos[posicionArreglo].getNombreArticulo(), 35));

                Image image = new Image(getClass().getResourceAsStream(articulos[posicionArreglo].getRutaImagen()));
                imgArticulo7.setImage(image);
            } else {
                this.boxArticulo7.setVisible(false);
            }

            // Octavo articulo
            posicionArreglo++;
            if (posicionArreglo < articulos.length) {
                this.boxArticulo8.setVisible(true);
                this.txtNombreArticulo8.setText(Articulo.recortarCadenaTitulo(articulos[posicionArreglo].getNombreArticulo(), 35));

                Image image = new Image(getClass().getResourceAsStream(articulos[posicionArreglo].getRutaImagen()));
                imgArticulo8.setImage(image);
            } else {
                this.boxArticulo8.setVisible(false);
            }

            // Noveno articulo
            posicionArreglo++;
            if (posicionArreglo < articulos.length) {
                this.boxArticulo9.setVisible(true);
                this.txtNombreArticulo9.setText(Articulo.recortarCadenaTitulo(articulos[posicionArreglo].getNombreArticulo(), 35));

                Image image = new Image(getClass().getResourceAsStream(articulos[posicionArreglo].getRutaImagen()));
                imgArticulo9.setImage(image);
            } else {
                this.boxArticulo9.setVisible(false);
            }

        } catch (Exception e) {
            System.out.println("Error al generar los articulos en el menu: " + e);
            System.out.println("Tamaño arreglo articulos: " + articulos.length);
        }
        //return posicionArreglo;
    }

    // Oculta los botones de cambiar de pantallas dependiendo la pagina en la que estés
    public void mostrarDeslizarVentanas() {
        if (paginaActual == 0) {
            this.btnPaginaIzquierda.setVisible(false);
            if (articulos.length > 9) {
                this.btnPaginaDerecha.setVisible(true);
            } else {
                this.btnPaginaDerecha.setVisible(false);
            }
        } else if (paginaActual == (articulos.length - 1) / ARTICULOSPORPAGINA) {
            this.btnPaginaDerecha.setVisible(false);
            this.btnPaginaIzquierda.setVisible(true);
        } else {
            this.btnPaginaDerecha.setVisible(true);
            this.btnPaginaIzquierda.setVisible(true);
        }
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
