/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

/**
 *
 *
 */
public class Articulo {
    private String nombreArticulo = "";
    private int idArticulo; // Guardar su posicion dentro del arreglo de articulos
    private double precio = 0;
    private String fecha = "";
    private String descripcion = "";
    private int unidadesDisponibles = 0;
    private String rutaImagen = "";
    
    private int cantidadAComprar = 0; //Variable que se usa solo cuando se quiere comprar un articulo en especifico
    
    public Articulo(){
    }

    public String getNombreArticulo() {
        return nombreArticulo;
    }

    public void setNombreArticulo(String nombreArticulo) {
        this.nombreArticulo = nombreArticulo;
    }
    
    public int getIdArticulo() {
        return idArticulo;
    }

    public void setIdArticulo(int idArticulo) {
        this.idArticulo = idArticulo;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public int getUnidadesDisponibles() {
        return unidadesDisponibles;
    }

    public void setUnidadesDisponibles(int unidadesDisponibles) {
        this.unidadesDisponibles = unidadesDisponibles;
    }

    public String getRutaImagen() {
        return rutaImagen;
    }

    public int getCantidadAComprar() {
        return cantidadAComprar;
    }

    public void setCantidadAComprar(int cantidadAComprar) {
        this.cantidadAComprar = cantidadAComprar;
    }
    
    
    
    //Se inicia el articulo con todos sus atributos
    public Articulo(String nombreArticulo, int idArticulo, double precio, String fecha, String descripcion, int unidadesDisponibles, String rutaImagen){
        this.nombreArticulo = nombreArticulo;
        this.idArticulo = idArticulo;
        this.precio = precio;
        this.fecha = fecha;
        this.descripcion = descripcion;
        this.unidadesDisponibles = unidadesDisponibles;
        this.rutaImagen = rutaImagen;
    }
    
    //Se inicia articulo con todas sus atributos pero sin su descripcion
    public Articulo(String nombreArticulo, int idArticulo, double precio, String fecha, int unidadesDisponibles, String rutaImagen){
        this.nombreArticulo = nombreArticulo;
        this.idArticulo = idArticulo;
        this.precio = precio;
        this.fecha = fecha;
        this.unidadesDisponibles = unidadesDisponibles;
        this.rutaImagen = rutaImagen;
    }
    
    // Se encarga de hacer mas grande un arreglo de articulos
    public static Articulo[] crearArregloArticulos( Articulo[] articulos, Articulo nuevoArticulo ){
        Articulo[] arreglo2;
        Articulo[] arregloFinal;
        
        if(articulos == null){
            articulos = new Articulo[1];
            articulos[0] = nuevoArticulo;
            arregloFinal = articulos;
        }
        else{
            arreglo2 = new Articulo[articulos.length+1];
            for(int i = 0; i < articulos.length; i++){
                arreglo2[i] = articulos[i];
            }
            arreglo2[arreglo2.length-1] = nuevoArticulo;
            arregloFinal = arreglo2;
        }
        return arregloFinal;
    }
    
    // Se encarga de hacer mas grande un arreglo de Strings
    public static String[] devolverArregloString( String[] cadenas, String nuevaCadena ){
        String[] arreglo2;
        String[] arregloFinal;
        
        if(cadenas == null){
            cadenas = new String[1];
            cadenas[0] = nuevaCadena;
            arregloFinal = cadenas;
        }
        else{
            arreglo2 = new String[cadenas.length+1];
            for(int i = 0; i < cadenas.length; i++){
                arreglo2[i] = cadenas[i];
            }
            arreglo2[arreglo2.length-1] = nuevaCadena;
            arregloFinal = arreglo2;
        }
        return arregloFinal;
    }
    
    // Se encarga de hacer mas grande un arreglo de ints
    public static int[] devolverArregloInt( int[] numeros, int nuevoNum ){
        int[] arreglo2;
        int[] arregloFinal;
        
        if(numeros == null){
            numeros = new int[1];
            numeros[0] = nuevoNum;
            arregloFinal = numeros;
        }
        else{
            arreglo2 = new int[numeros.length+1];
            for(int i = 0; i < numeros.length; i++){
                arreglo2[i] = numeros[i];
            }
            arreglo2[arreglo2.length-1] = nuevoNum;
            arregloFinal = arreglo2;
        }
        return arregloFinal;
    }
    
    // Se encarga de hacer mas grande un arreglo de double
    public static double[] devolverArregloDouble( double[] numDecimales, double nuevoNumDecimal ){
        double[] arreglo2;
        double[] arregloFinal;
        
        if(numDecimales == null){
            numDecimales = new double[1];
            numDecimales[0] = nuevoNumDecimal;
            arregloFinal = numDecimales;
        }
        else{
            arreglo2 = new double[numDecimales.length+1];
            for(int i = 0; i < numDecimales.length; i++){
                arreglo2[i] = numDecimales[i];
            }
            arreglo2[arreglo2.length-1] = nuevoNumDecimal;
            arregloFinal = arreglo2;
        }
        return arregloFinal;
    }
    
    // Se encarga de recortar los titulos para que no hagan crecer la etiqueta de texto
    public static String recortarCadenaTitulo( String cadena, int limiteLentras ){
        String subcadena = "";
        
        if( cadena.length() > limiteLentras ){
            subcadena = cadena.substring( 0, limiteLentras-4 ) + "...";
        }
        else{
            subcadena = cadena;
        }
        
        return subcadena;
    }
    
}
