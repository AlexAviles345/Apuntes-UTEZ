import java.util.Scanner;
public class OperadorTernario {
    public static void main(String[] args) throws Exception {
        //Definir variables
        Scanner leer = new Scanner(System.in);
        int num;

        //Pedir numero al usuario
        System.out.print("Ingrese un numero: ");
        num = leer.nextInt();

        //Mostrar los datos del numero al usuario
        System.out.println("\nDatos del numero " + num + "...");
        System.out.println((num >= 0) ? "Es positivo" : "Es negativo");
        System.out.println((num % 2 == 0) ? "Es par" : "Es impar");
        System.out.println((num % 5 == 0) ? "Es multiplo de 5" : "No es multiplo de 5");
        System.out.println((num % 10 == 0) ? "Es multiplo de 10" : "No es multiplo de 10");
        System.out.println((num > 100) ? "Es mayor que 100" : "Es menor que 100");
    }
}
