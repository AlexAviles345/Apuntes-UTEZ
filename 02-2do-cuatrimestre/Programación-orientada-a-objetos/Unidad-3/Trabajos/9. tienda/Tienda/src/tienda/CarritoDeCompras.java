/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tienda;

/**
 *
 *
 */
import java.util.ArrayList;

public class CarritoDeCompras {

    ArrayList<String> nombreArticulos = new ArrayList<>();
    ArrayList<Integer> idArticulos = new ArrayList<>();
    ArrayList<Integer> cantidadArticulos = new ArrayList<>();

    public int tamañoCarrito() {
        int tamaño = nombreArticulos.size();
        return tamaño;
    }

    public void agregarArticulo(String nombreArticulo, int idArticulos, int cantidadArticulos) {
        this.nombreArticulos.add(nombreArticulo);
        this.idArticulos.add(idArticulos);
        this.cantidadArticulos.add(cantidadArticulos);
    }

    public void vaciarCarritoCompras() {
        nombreArticulos.clear();
        this.idArticulos.clear();
        this.cantidadArticulos.clear();
    }

    public void eliminarArticulo(int posicion) {
        this.nombreArticulos.remove(posicion);
        this.idArticulos.remove(posicion);
        this.cantidadArticulos.remove(posicion);
    }

    public int getIdArticuloCarrito(int posicion) {
        int id = idArticulos.get(posicion);
        return id;
    }

    public int getCantidadArticuloCarrito(int posicion) {
        int cantidad = cantidadArticulos.get(posicion);
        return cantidad;
    }

    public String mostrarContenidoCarrito() {
        String cadena = "\nContenido del carrito: \n";
        if (nombreArticulos != null && nombreArticulos.size() != 0) {
            for (int i = 0; i < nombreArticulos.size(); i++) {
                cadena += nombreArticulos.get(i) + ", " + cantidadArticulos.get(i) + " unidades\n";
            }
        } else {
            cadena += "No hay articulos disponibles en el carrito";
        }

        return cadena;
    }

    public double calcularTotalCompra(Producto[] productos) {
        double totalCompra = 0;
        for (int i = 0; i < productos.length; i++) {
            if (nombreArticulos.contains(productos[i].getNombre())) {
                totalCompra += productos[i].getPrecio();
            }
        }
        return totalCompra;
    }

}
