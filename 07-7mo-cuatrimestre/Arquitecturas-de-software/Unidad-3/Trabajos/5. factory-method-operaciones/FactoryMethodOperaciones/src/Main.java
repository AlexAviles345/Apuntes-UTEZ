import java.util.List;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);


        //Arreglo de numeros
        int[] numeros = new int[10];

        // Solicitar los 10 números
        System.out.println("Por favor ingrese 10 números:");
        for (int i = 0; i < 10; i++) {
            System.out.print("Número " + (i + 1) + ": ");
            numeros[i] = scanner.nextInt();
        }


        FabricaCalcular fabricaInversor = new FabricaInversor();
        FabricaCalcular fabricaMedia = new FabricaMedia();
        FabricaCalcular fabricaMediana = new FabricaMediana();
        FabricaCalcular fabricaModa = new FabricaModa();

        Inversor inversor = (Inversor) fabricaInversor.iniciar();
        Operacion media = fabricaMedia.iniciar();
        Operacion mediana = fabricaMediana.iniciar();
        Operacion moda = fabricaModa.iniciar();

        // Ejecutar todas las operaciones

        // Calcular la mediana
        double medianaResult = (double) mediana.iniciar(numeros);
        System.out.println("Mediana: " + medianaResult);

        // Calcular la moda
        List<Integer> modaResult = (List<Integer>) moda.iniciar(numeros);
        System.out.println("Moda: " + modaResult);

        // Calcular la media
        double mediaResult = (double) media.iniciar(numeros);
        System.out.println("Media: " + mediaResult);

        // Mostrar numeros invertidos
        int[] numerosInvertidos = inversor.invertir(numeros);
        System.out.print("Lista de numeros invertida: ");
        for(int numero: numerosInvertidos){
            System.out.print(numero + ", ");
        }
    }
}