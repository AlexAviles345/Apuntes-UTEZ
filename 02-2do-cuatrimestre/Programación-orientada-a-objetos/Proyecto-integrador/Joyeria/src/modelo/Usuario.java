/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 *
 */
import java.util.ArrayList;

public abstract class Usuario {
    
    //Datos generales del usuario
    protected String nombre = "", apellidoPaterno = "", apellidoMaterno = "", nombreCompleto = "";
    protected String fechaNacimiento = "";
    protected String direccion = "";
    protected String tipoUsuario = ""; // "Cliente" o "Administrador"
    protected double cantidadDinero = 0;
    protected boolean estado = false;
    
    //Datos de la cuenta del usuario
    protected int idCuenta;
    protected String usuarioCuenta = "";
    protected String correoElectronico = "";
    protected String contraseña = "";
    
    //Datos con respecto a las compras
    protected int numArticulosComprados = 0;
    protected double dineroGastado = 0; // Dinero que ha gastado todo el usuario
    protected double cantidadDescuento = 0;
    
    //Carrito de compras
    protected ArrayList<Integer> idArticulos = new ArrayList<>(); // Guarda la posicion del articulo en el arreglo de articulos
    protected ArrayList<Integer> cantidadArticulos = new ArrayList<>(); // Guarda la cantidad de articulos
    
    public Usuario(){
    }
    
    // Crear un usuario datos personales
    public Usuario( int idCuenta, String nombre, String apellidoPaterno, String apellidoMaterno, String fechaNacimiento, String direccion, String usuarioCuenta, boolean estado, String correoElectronico, String contraseña) {
        this.idCuenta = idCuenta;
        this.nombre = nombre;
        this.apellidoPaterno = apellidoPaterno;
        this.apellidoMaterno = apellidoMaterno;
        this.fechaNacimiento = fechaNacimiento;
        this.direccion = direccion;
        this.usuarioCuenta = usuarioCuenta;
        this.estado = estado;
        this.correoElectronico = correoElectronico;
        this.contraseña = contraseña;
        crearNombreCompleto();
    }
    
    // Crear solamente un usuario sin datos personales
    public Usuario( int idCuenta, String usuarioCuenta, boolean estado, String correoElectronico, String contraseña) {
        this.idCuenta = idCuenta;
        this.usuarioCuenta = usuarioCuenta;
        this.estado = estado;
        this.correoElectronico = correoElectronico;
        this.contraseña = contraseña;
    }
    
    public abstract void calcularDescuento();
    
    public abstract String mensajeDescuentosDisponibles();

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellidoPaterno() {
        return apellidoPaterno;
    }

    public void setApellidoPaterno(String apellidoPaterno) {
        this.apellidoPaterno = apellidoPaterno;
    }

    public String getApellidoMaterno() {
        return apellidoMaterno;
    }

    public void setApellidoMaterno(String apellidoMaterno) {
        this.apellidoMaterno = apellidoMaterno;
    }

    public int getIdCuenta() {
        return idCuenta;
    }

    public void setIdCuenta(int idCuenta) {
        this.idCuenta = idCuenta;
    }

    public boolean isEstado() {
        return estado;
    }

    public void setEstado(boolean estado) {
        this.estado = estado;
    }
    
    public void crearNombreCompleto(){
        nombreCompleto = nombre + " " + apellidoPaterno + " " + apellidoMaterno;
    }
    
    public String getNombreCompleto(){
        return nombreCompleto;
    }
    
    public String getUsuarioCuenta() {
        return usuarioCuenta;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public void setUsuarioCuenta(String usuarioCuenta) {
        this.usuarioCuenta = usuarioCuenta;
    }

    public String getCorreoElectronico() {
        return correoElectronico;
    }

    public void setCorreoElectronico(String correoElectronico) {
        this.correoElectronico = correoElectronico;
    }

    public String getContraseña() {
        return contraseña;
    }

    public void setContraseña(String contraseña) {
        this.contraseña = contraseña;
    }
    
    public String getTipoUsuario() {
        return tipoUsuario;
    }

    public String getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(String fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }
    
    public double getCantidadDinero() {
        return cantidadDinero;
    }

    public void construirNombreCompleto(){
        nombreCompleto = nombre + " " + apellidoPaterno + " " + apellidoMaterno;
    }
    
    public void setCantidadDinero(double cantidadDinero) {
        this.cantidadDinero = cantidadDinero;
    }

    public int getNumArticulosComprados() {
        return numArticulosComprados;
    }

    public void setNumArticulosComprados(int numArticulosComprados) {
        this.numArticulosComprados = numArticulosComprados;
    }

    public double getCantidadDescuento() {
        return cantidadDescuento;
    }

    public void agregarDineroGastado(double dineroGastado) {
        this.dineroGastado += dineroGastado;
    }
    
    // Obtiene el id del producto del arreglo de articulos
    public int getIdArticuloCarrito( int posicion ){
        int id = idArticulos.get(posicion);
        return id;
    }
    
    // Obtiene la cantidad solicitada de un articulo
    public int getCantidadArticuloCarrito( int posicion ){
        int cantidadSolicitada = cantidadArticulos.get(posicion);
        return cantidadSolicitada;
    }
    
    // Devuelve el tamaño del carrito
    public int getTamañoCarrito(){
        return idArticulos.size();
    }
    
    // Actualiza la cantidad de un articulo
    public void setCantidadArticuloCarrito( int posicion, int cantidad ){
        cantidadArticulos.set(posicion, cantidad);
    }
    
    public void vaciarCarritoCompras(){
        idArticulos.clear();
        cantidadArticulos.clear();
    }
    
    // Se encarga de actualizar el arreglo de carrito ya hecho dependiendo de los articulos disponibles
    public void actualizarArticulosCarrito( int posicion, int articulosDisponibles ){
        if( articulosDisponibles > 0 ){
            if( articulosDisponibles < cantidadArticulos.get(posicion)){
                cantidadArticulos.set(posicion, articulosDisponibles);
            }
        }
        else{
            eliminarArticuloCarrito(posicion);
        }
    }
    
    // Agrega el nuevo articulo al carrito
    public void agregarArticuloCarrito( int idNuevoArticulo, int cantidad ){
        idArticulos.add(idNuevoArticulo);
        cantidadArticulos.add(cantidad);
    }
    
    // Busca que el usuario tenga dentro de su carrito el articulo seleccionado
    public boolean existenciaArticuloCarrito( int idArticulo ){
        return idArticulos.contains(idArticulo);
    }
    
    // Encuentra un articulo especifico del carrito
    public int encontrarArticuloCarrito( int idArticulo ){
        
        int posicion = -1;
        
        for( int i = 0; i < idArticulos.size(); i++ ){
            if( idArticulos.get(i) == idArticulo ){
                posicion = i;
                break;
            }
        }
        
        return posicion;
    }
    
    // Elimina un articulo especifico del carrito
    public void eliminarArticuloCarrito( int idArticulo ){
        
        int posicion = encontrarArticuloCarrito( idArticulo );
        
        idArticulos.remove(posicion);
        cantidadArticulos.remove(posicion);
        
    }
    
}
