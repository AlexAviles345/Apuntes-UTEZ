import java.util.Scanner;
public class App {
    public static void main(String[] args) throws Exception {
        Scanner leer = new Scanner(System.in);
        Operaciones operaciones = new Operaciones();

        System.out.print("Ingresa un numero: ");
        int numero = leer.nextInt();

        System.out.println("Fibonacci recursivo: " + operaciones.fibonacciRecursivo(numero));
        System.out.println("Fibonacci iterativo: " + operaciones.fibonacciIterativo(numero));
    }
}
