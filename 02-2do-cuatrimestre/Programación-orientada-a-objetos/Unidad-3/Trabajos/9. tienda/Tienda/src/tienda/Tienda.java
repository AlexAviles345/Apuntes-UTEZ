/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tienda;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 *
 */
public class Tienda {

    public static Producto[] productos = crearArregloProductos();
    public static CarritoDeCompras carrito = new CarritoDeCompras();

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        Scanner leer = new Scanner(System.in);
        int opc = 0, opc2 = 0, opc3 = 0, cantidadProductos = 0;
        double dineroUsuario = 500;

        do {
            System.out.println("\nOPCIONES");
            System.out.println("1. Ver articulos disponibles");
            System.out.println("2. Ver contenido del carrito");
            System.out.println("3. Agregar articulo al carrito");
            System.out.println("4. Comprar contenido carrito");
            System.out.println("5. Eliminar articulo de carrito");
            System.out.println("6. Salir");
            System.out.print("Seleccione una opcion: ");
            opc = leer.nextInt();

            switch (opc) {
                case 1:
                    System.out.println("\nArticulos disponibles");
                    System.out.println(verArticulosDisponibles(productos));
                    break;

                case 2:
                    System.out.println(carrito.mostrarContenidoCarrito());
                    break;

                case 3:
                    do {
                        System.out.println("\nLISTA DE ARTICULOS");
                        System.out.print(verArticulosDisponibles(productos));
                        System.out.println("6. Salir\n");
                        System.out.print("Seleccione un articulo para agregar al carrito: ");
                        opc2 = leer.nextInt();

                        if (opc2 != 6) {
                            do {
                                System.out.print("Ingrese el numero de unidades que desea: ");
                                cantidadProductos = leer.nextInt();

                                if (!(cantidadProductos > 0 && cantidadProductos <= productos[opc2 - 1].getCantidad())) {
                                    System.out.println("Solo puede obtener como maximo " + productos[opc2 - 1].getCantidad() + " unidades");
                                } else {
                                    carrito.agregarArticulo(productos[opc2 - 1].getNombre(), opc2 - 1, cantidadProductos);
                                    System.out.println("Has agregado correctamente las unidades al carrito");
                                }
                            } while (!(cantidadProductos > 0 && cantidadProductos <= productos[opc2 - 1].getCantidad()));
                        }

                    } while (opc2 != 6);
                    break;

                case 4:
                    double totalPago = 0;

                    if (carrito.tamañoCarrito() > 0) {

                        System.out.println(carrito.mostrarContenidoCarrito());
                        System.out.println("Saldo disponible: $" + dineroUsuario);

                        for (int i = 0; i < carrito.tamañoCarrito(); i++) {
                            totalPago += productos[carrito.getIdArticuloCarrito(i)].getPrecio() * carrito.getCantidadArticuloCarrito(i);
                        }

                        System.out.println("El total es de $" + totalPago + ", seguro que desea comprar? 1)Si  2)No ");
                        opc3 = leer.nextInt();

                        if (opc3 != 2) {

                            if (dineroUsuario >= totalPago) {

                                for (int i = 0; i < carrito.tamañoCarrito(); i++) {
                                    int cantidadAnterior = productos[carrito.getIdArticuloCarrito(i)].getCantidad();
                                    productos[carrito.getIdArticuloCarrito(i)].setCantidad(cantidadAnterior - carrito.getCantidadArticuloCarrito(i));
                                }

                                carrito.vaciarCarritoCompras();
                                
                                dineroUsuario -= totalPago;
                                System.out.println("Compra realizada exitosamente!!");
                                
                            } else {
                                System.out.println("Dinero insuficiente");
                            }

                        }

                    } else {
                        System.out.println("El carrito no tiene articulos actualmente");
                    }

                    break;

                case 5:
                    
                    System.out.println(carrito.mostrarContenidoCarrito());
                    System.out.print("Que articulo desea eliminar?: ");
                    opc2 = leer.nextInt();
                    if (opc != carrito.tamañoCarrito()+1) {
                        carrito.eliminarArticulo(opc2-1);
                        System.out.println("Articulo eliminado correctamente");
                    }
                    
                    break;

                default:
                    System.out.println("Opcion incorrecta");
            }

        } while (opc != 6);

    }

    public static Producto[] crearArregloProductos() {
        Producto[] productos = new Producto[5];

        productos[0] = new Producto();
        productos[0].setNombre("Arroz");
        productos[0].setPrecio(20);
        productos[0].setCantidad(5);

        productos[1] = new Producto();
        productos[1].setNombre("Leche");
        productos[1].setPrecio(19);
        productos[1].setCantidad(10);

        productos[2] = new Producto();
        productos[2].setNombre("Pan");
        productos[2].setPrecio(9);
        productos[2].setCantidad(20);

        productos[3] = new Producto();
        productos[3].setNombre("Bistec");
        productos[3].setPrecio(50);
        productos[3].setCantidad(15);

        productos[4] = new Producto();
        productos[4].setNombre("Fideos");
        productos[4].setPrecio(35);
        productos[4].setCantidad(17);

        return productos;
    }

    public static String verArticulosDisponibles(Producto[] productos) {
        String articulos = "";
        for (int i = 0; i < productos.length; i++) {
            if (productos[i].getCantidad() > 0) {
                articulos += (i + 1) + ". " + productos[i].getNombre() + ", precio: $" + productos[i].getPrecio() + ", cantidad: " + productos[i].getCantidad() + "\n";
            }
        }
        return articulos;
    }

}
