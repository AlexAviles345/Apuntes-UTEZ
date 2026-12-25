import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner leer = new Scanner(System.in);
        Operaciones operacion = new Operaciones();
        int opc = 0;
        do {
            System.out.println("\nMenu");
            System.out.println("1.- Sumar matrices");
            System.out.println("2.- Multiplicacion de matrices");
            System.out.println("3.- Suma de elementos en diagonal principal");
            System.out.println("4.- Salir");
            System.out.print("Elige una opcion: ");
            opc = leer.nextInt();

            switch (opc) {
                case 1:
                    operacion.sumarMatrices();
                    break;

                case 2:
                    operacion.multiplicarMatrices();
                    break;

                case 3:
                    operacion.sumarDiagonalMatrices();
                    break;

                case 4:
                    System.out.println("Saliendo del programa");
                    break;

                default:
                    System.out.println("Opcion incorrecta");
            }
        } while (opc != 4);
    }
}
