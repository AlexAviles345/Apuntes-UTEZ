import java.util.List;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Unica instancia
        CalculadoraSingleton calculadoraSingleton = CalculadoraSingleton.getInstancie();

        //Arreglo de numeros
        int[] numeros = new int[10];

        // Solicitar los 10 números
        System.out.println("Por favor ingrese 10 números:");
        for (int i = 0; i < 10; i++) {
            System.out.print("Número " + (i + 1) + ": ");
            numeros[i] = scanner.nextInt();
        }



        // Calcular la Media
        double media = calculadoraSingleton.calcularMedia(numeros);
        System.out.println("Media: " + media);

        // Calcular la Mediana
        double mediana = calculadoraSingleton.calcularMediana(numeros);
        System.out.println("Mediana: " + mediana);

        // Calcular la Moda
        List<Integer> modas = calculadoraSingleton.calcularModa(numeros);
        System.out.println("numero 0: " + modas.get(0));
        System.out.println("numero 1: " + modas.get(1));
    }
}