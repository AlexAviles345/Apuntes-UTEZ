import java.util.Scanner;
public class TrianguloInvertido
 {
    public static void main(String[] args) throws Exception {
        // Definir variables
        Scanner leer = new Scanner(System.in);
        int altura, signos = 0;

        //Pedir datos al usuario
        System.out.print("Ingresa el tamaño del triangulo: ");
        altura = leer.nextInt();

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
