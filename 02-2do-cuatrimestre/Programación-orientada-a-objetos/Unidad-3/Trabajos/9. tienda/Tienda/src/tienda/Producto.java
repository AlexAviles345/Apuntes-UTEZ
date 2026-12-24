/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tienda;

/**
 *
 *
 */
public class Producto {
    
    private String nombre;
    private double precio;
    private int cantidad;

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }
    
//    public Producto[] restarProductos( Producto[] productos, String[] productosComprados ){
//        for(int i = 0; i < productosComprados.length; i++){
//            for(int i = 0; i < productosComprados.length; i++){
//                if(productos.contains(productosComprados[i])){
//                totalCompra += productos[i].getPrecio();
//                }
//            }
//            if(productos.contains(productosComprados[i])){
//                totalCompra += productos[i].getPrecio();
//            }
//        }
//        return totalCompra;
//    }
    
}
