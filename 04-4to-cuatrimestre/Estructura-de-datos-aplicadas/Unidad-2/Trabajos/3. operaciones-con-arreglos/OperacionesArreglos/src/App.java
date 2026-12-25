import java.util.Arrays;
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner leer = new Scanner(System.in);
        Operaciones operacion = new Operaciones();
        int opc = 0, tamañoArreglo = 0;
        int[] arregloFinal;

        do {
            System.out.println("\n------------------");
            System.out.println("       MENU");
            System.out.println("-------------------");
            System.out.println("1.- Producto escalar de dos arreglos");
            System.out.println("2.- Concatenar dos arreglos");
            System.out.println("3.- Eliminar duplicados en un arreglo");
            System.out.println("4.- Salir \n");
            System.out.print("Seleccione una opcion: ");
            opc = leer.nextInt();

            switch (opc) {
                case 1:
                    System.out.print("Ingrese el tamaño de los arreglos: ");
                    tamañoArreglo = leer.nextInt();

                    arregloFinal = operacion.productoEscalar(tamañoArreglo);
                    System.out.println("Arreglo 3: " + Arrays.toString(arregloFinal) + " (suma escalar)");
                    break;
            
                case 2:
                    System.out.print("Ingrese el tamaño de los arreglos: ");
                    tamañoArreglo = leer.nextInt();

                    arregloFinal = operacion.concatenarArreglo(tamañoArreglo);
                    System.out.println("La concatenacion de los arreglos anteriores es: " + Arrays.toString(arregloFinal));
                    break;

                case 3:
                    arregloFinal = operacion.eliminarDuplicados();
                    System.out.println("Arreglo sin numeros repetidos: " + Arrays.toString(arregloFinal));
                    break;

                case 4:
                    System.out.println("Saliendo del programa...");
                    break;

                default:
                    System.out.println("Opcion no válida");
            }

        } while (opc != 4);
    }
}
