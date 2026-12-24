/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package controlador;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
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
public class GestionAppController implements Initializable {
    
    private Administrador admin = null;
    private Cliente[] clientes = null;
    private Articulo[] articulos = null;
    
    private MenuPrincipalController menuPrincipal;
    private Stage stage;
    
    private String tipoAdministracion = "Clientes";

    // Variables de apoyo
    private String nombreArticulo, descripcion;
    private double precio;
    private int unidadesDisponibles;
    
    @FXML
    private Text btnClientes;
    @FXML
    private Text btnArticulos;
    @FXML
    private Text tituloOpcion;
    @FXML
    private Text tituloBuscarId;
    @FXML
    private TextField textBuscarId;
    @FXML
    private Button btnBuscar;
    @FXML
    private Button btnRegresarMenu;
    @FXML
    private HBox boxMostrarInformacion;
    @FXML
    private Button btnAccionObjetoBuscado;
    @FXML
    private HBox boxMostrarProducto;
    @FXML
    private ImageView imgArticulo;
    @FXML
    private TextField textNombreArticulo;
    @FXML
    private TextField textPrecioArticulo;
    @FXML
    private TextField textCantidadArticulos;
    @FXML
    private TextArea textDescripcionArticulo;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }
    
    @FXML
    private void clickRegresarMenu(ActionEvent event) {
        menuPrincipal.show(articulos, clientes, admin);
        this.stage.close();
    }
    
    @FXML
    private void btnBuscar(ActionEvent event) {
        
        String tipoBusqueda = "";
        
        if (tipoAdministracion.equalsIgnoreCase("Clientes")) {
            tipoBusqueda = "cliente";
        } else {
            tipoBusqueda = "articulo";
        }
        
        ocultarElementosPantalla();
        if (this.textBuscarId.getText() != "") {
            
            if (tipoAdministracion.equalsIgnoreCase("Clientes")) {
                mostrarClienteBuscado(Integer.parseInt(this.textBuscarId.getText()));
            } else if (tipoAdministracion.equalsIgnoreCase("Articulos")) {
                mostrarArticuloBuscado(Integer.parseInt(this.textBuscarId.getText()));
            }
        } else {
            mandarNotificacionUsuario(2, "Advertencia", "Por favor ingrese un id de un " + tipoBusqueda);
        }
    }
    
    @FXML
    private void clickClientes(MouseEvent event) {
        ocultarElementosPantalla();
        definirElementos("Clientes");
    }
    
    @FXML
    private void clickArticulos(MouseEvent event) {
        ocultarElementosPantalla();
        definirElementos("Articulos");
    }
    
    @FXML
    private void clickAccionObjetoBuscado(ActionEvent event) {
        
        String tipoBusqueda = "";
        int id = -1;
        
        if (tipoAdministracion.equalsIgnoreCase("Clientes")) {
            tipoBusqueda = "cliente";
        } else {
            tipoBusqueda = "articulo";
        }

        // Se encarga de realizar la accion asignada al boton
        if (!this.textBuscarId.getText().equals("")) {
            
            id = Integer.parseInt(this.textBuscarId.getText());
            
            if (tipoAdministracion.equalsIgnoreCase("Clientes")) {

                verificarCambiosCliente(id);
                mostrarClienteBuscado(id);
                
            } else if (tipoAdministracion.equalsIgnoreCase("Articulos")) {
                
                verificarCambiosArticulo(id);
                mostrarArticuloBuscado(id);
                
            }
        } else {
            mandarNotificacionUsuario(1, "Información", "No ha ingresado  nungun " + tipoBusqueda);
        }
        
    }

    // Se le asignan estos valores al controller cuando es cambiado a esta pantalla
    public void init(Stage stage, MenuPrincipalController menuPrincipal, Articulo[] articulos, Cliente[] clientes, Administrador admin) {
        this.admin = admin;
        this.articulos = articulos;
        this.clientes = clientes;
        this.menuPrincipal = menuPrincipal;
        this.stage = stage;
        //construirPantallaArticulo();
        ocultarElementosPantalla();
    }

    // Muestra el perfil del cliente que se haya buscado
    private void mostrarClienteBuscado(int idCliente) {
        
        if (idCliente >= 0 && idCliente < clientes.length) {
            
            this.boxMostrarInformacion.getChildren().clear();
            this.boxMostrarInformacion.setManaged(true);
            this.btnAccionObjetoBuscado.setVisible(true);

            // Se crea la imagen del articulo
            HBox hbox = new HBox();
            hbox.setMinWidth(123);
            hbox.setMinHeight(103);
            hbox.setPadding(new Insets(0, 0, 0, 20));
            this.boxMostrarInformacion.getChildren().add(hbox);
            ImageView imagenArticulo = new ImageView();
            imagenArticulo.setFitWidth(123);
            imagenArticulo.setFitHeight(103);
            imagenArticulo.setPreserveRatio(true);
            //imagenArticulo.setImage(new Image("/recursos/joya_0001.jpeg"));
            hbox.getChildren().add(imagenArticulo);

            // Se crea los textos de informacion del usuario
            VBox vbox2 = new VBox();
            vbox2.setSpacing(10);
            this.boxMostrarInformacion.getChildren().add(vbox2);
            vbox2.setPadding(new Insets(0, 0, 0, 20));
            
            Text text = new Text("Id de cliente: " + idCliente);
            vbox2.getChildren().add(text);
            Text text2 = new Text("Nombre: " + clientes[idCliente].getNombreCompleto());
            vbox2.getChildren().add(text2);
            Text text3 = new Text("Cantidad de articulos comprados: " + clientes[idCliente].getNumArticulosComprados());
            vbox2.getChildren().add(text3);
            Text text4 = new Text("Estado: " + clientes[idCliente].isEstado());
            vbox2.getChildren().add(text4);

            // Se modifica el boton de suspender cuenta
            if (clientes[idCliente].isEstado()) {
                this.btnAccionObjetoBuscado.setText("Suspender cuenta");
            } else {
                this.btnAccionObjetoBuscado.setText("Activar cuenta");
            }
            
        } else {
            ocultarElementosPantalla();
            this.textBuscarId.setText("");
            mandarNotificacionUsuario(2, "Advertencia", "No se ha encontrado el usuario especificado");
        }
        
    }

    // Muestra el articulo que se haya buscado
    private void mostrarArticuloBuscado(int idArticulo) {
        
        if (idArticulo >= 0 && idArticulo < articulos.length) {
            
            obtenerDatosArticulo(idArticulo);
            
            this.boxMostrarProducto.setManaged(true);
            this.boxMostrarProducto.setVisible(true);
            this.btnAccionObjetoBuscado.setVisible(true);
            
            this.imgArticulo.setImage(new Image(articulos[idArticulo].getRutaImagen()));
            this.textNombreArticulo.setText(nombreArticulo);
            this.textPrecioArticulo.setText(precio + "");
            this.textCantidadArticulos.setText(unidadesDisponibles + "");
            this.textDescripcionArticulo.setText(descripcion);
            
        } else {
            ocultarElementosPantalla();
            this.textBuscarId.setText("");
            mandarNotificacionUsuario(2, "Advertencia", "No se ha encontrado el articulo especificado");
        }
        
    }

    // Verifica que el usuario haya hecho 
    public void verificarCambiosArticulo(int idArticulo) {
        
        Alert alerta = new Alert(Alert.AlertType.CONFIRMATION);
        
        if (!(nombreArticulo.equals(this.textNombreArticulo.getText())
                && descripcion.equals(this.textDescripcionArticulo.getText())
                && precio == Double.parseDouble(this.textPrecioArticulo.getText())
                && unidadesDisponibles == Integer.parseInt(this.textCantidadArticulos.getText()))) {

            // Se crea la alerta
            alerta.setTitle("Confirmación");
            alerta.setHeaderText("¿Desea guardar los cambios?");
            
            ButtonType btnRespuestaSi = new ButtonType("Sí");
            ButtonType btnRespuestaNo = new ButtonType("No");

            // Se asignan los botones a la alerta
            alerta.getButtonTypes().setAll(btnRespuestaSi, btnRespuestaNo);
            
            alerta.showAndWait().ifPresent(response -> {
                if (response == btnRespuestaSi) {
                    
                    if (Double.parseDouble(this.textPrecioArticulo.getText()) >= 0) {
                        if (Integer.parseInt(this.textCantidadArticulos.getText()) >= 0) {
                            // Se guardar los nuevos datos en el articulo
                            articulos[idArticulo].setNombreArticulo(this.textNombreArticulo.getText());
                            articulos[idArticulo].setDescripcion(this.textDescripcionArticulo.getText());
                            articulos[idArticulo].setPrecio(Double.parseDouble(this.textPrecioArticulo.getText()));
                            articulos[idArticulo].setUnidadesDisponibles(Integer.parseInt(this.textCantidadArticulos.getText()));
                            mandarNotificacionUsuario(1, "Información", "Se han realizado los cambios correctamente");
                            obtenerDatosArticulo(idArticulo);
                        } else {
                            mandarNotificacionUsuario(2, "Advertencia", " La cantidad de unidades disponibles por articulo tiene que ser mayor o igual a 0");
                        }
                    } else {
                        mandarNotificacionUsuario(2, "Advertencia", " El precio tiene que ser mayor o igual a 0");
                    }
                    
                } else if (response == btnRespuestaNo) {
                    
                }
            });
            
        } else {
            mandarNotificacionUsuario(1, "Información", "Aun no ha realizado ningun cambio");
        }
        
    }

    // Verifica que el usuario haya hecho 
    public void verificarCambiosCliente(int idCliente) {
        
        Alert alerta = new Alert(Alert.AlertType.CONFIRMATION);
        String msjHabilitar = "";
        
        if(clientes[idCliente].isEstado()){
            msjHabilitar = "suspender";
        }
        else{
            msjHabilitar = "habilitar";
        }

        // Se crea la alerta
        alerta.setTitle("Confirmación");
        alerta.setHeaderText("¿Seguro que desea " + msjHabilitar + " la cuenta del cliente?");
        
        ButtonType btnRespuestaSi = new ButtonType("Sí");
        ButtonType btnRespuestaNo = new ButtonType("No");

        // Se asignan los botones a la alerta
        alerta.getButtonTypes().setAll(btnRespuestaSi, btnRespuestaNo);
        
        alerta.showAndWait().ifPresent(response -> {
            if (response == btnRespuestaSi) {
                
                if(clientes[idCliente].isEstado()){
                    clientes[idCliente].setEstado(false);
                    mandarNotificacionUsuario(1, "Información", "Se ha suspendido la cuenta del cliente exitosamente");
                }
                else{
                    clientes[idCliente].setEstado(true);
                    mandarNotificacionUsuario(1, "Información", "Se ha habilitado la cuenta del cliente exitosamente");
                }
                
                
            } else if (response == btnRespuestaNo) {
                
            }
        });
        
    }

    //Obtiene los datos del articulo, de los cuadros de texto
    public void obtenerDatosArticulo(int idArticulo) {
        nombreArticulo = articulos[idArticulo].getNombreArticulo();
        descripcion = articulos[idArticulo].getDescripcion();
        precio = articulos[idArticulo].getPrecio();
        unidadesDisponibles = articulos[idArticulo].getUnidadesDisponibles();
    }

    // Oculta todos los elemntos referentes a la busqueda
    public void ocultarElementosPantalla() {
        this.boxMostrarProducto.setManaged(false);
        this.boxMostrarProducto.setVisible(false);
        this.boxMostrarInformacion.getChildren().clear();
        this.boxMostrarInformacion.setManaged(false);
        this.btnAccionObjetoBuscado.setVisible(false);
    }

    // Define los elementos de la pantalla dependiendo del tipo de menu que se este mostrando
    public void definirElementos(String tipoPantalla) {
        
        this.textBuscarId.setText("");
        
        if (tipoPantalla.equalsIgnoreCase("Clientes")) {
            this.tipoAdministracion = "Clientes";
            this.tituloOpcion.setText("Clientes");
            this.tituloBuscarId.setText("Id del cliente: ");
            this.btnAccionObjetoBuscado.setText("Suspender cuenta");
        } else if (tipoPantalla.equalsIgnoreCase("Articulos")) {
            this.tipoAdministracion = "Articulos";
            this.tituloOpcion.setText("Articulos");
            this.tituloBuscarId.setText("Id del articulo: ");
            this.btnAccionObjetoBuscado.setText("Guardar cambios");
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
