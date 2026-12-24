import java.util.Scanner;
public class Triangulos {
    public static void main(String[] args) throws Exception {
        // Definir variables
        Scanner leer = new Scanner(System.in);
        int altura, signos = 0;

        //Pedir datos al usuario
        System.out.print("Ingresa el numero de filas del triangulo: ");
        altura = leer.nextInt();

        System.out.println("\nTriangulo de izquierda a derecha");
        // For para recorrer las filas del triangulo
        for(int i = 0; i < altura; i++){
            // For para imprimir los asteriscos
            for(int j = 0; j < i+1; j++){
                System.out.print("*");
            }
            System.out.println();
        }

        System.out.println("\nTriangulo de derecha a izquierda");
        // For para recorrer las filas del triangulo
        for(int i = 0; i < altura; i++){
            signos++; // Cuenta cuantos * hay en una fila

            // For para imprimir los espacios
            for(int j = 0; j < altura-signos; j++){
                System.out.print(" ");
            }

            // For para imprimir los asteriscos
            for(int k = 0; k < signos; k++){
                System.out.print("*");
            }
            System.out.println("");
        }
    }
}
