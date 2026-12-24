import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner leer = new Scanner(System.in);
        int primerNumero = 0; 
        int segundoNumero = 0;
        int resultado = 0;

        System.out.println("Dame el primer numero: ");
        primerNumero = leer.nextInt();

        System.out.println("Dame el segundo numero: ");
        segundoNumero = leer.nextInt();

        resultado = primerNumero + segundoNumero;

        System.out.println("El resultado es: " + resultado);
    }
}
