import java.util.Scanner;
public class App {
    public static void main(String[] args) throws Exception {
        Scanner leer = new Scanner(System.in);

        String[] galletas = new String[5];
        double[] precios = { 18, 18, 20, 16, 17 };
        int numero18 = 0;
        double total = 0;

        // galletas[4] = "triki trakes";
        // galletas[0] = "Emperador";
        // galletas[1] = "Chokis";
        // galletas[2] = "Principe";
        // galletas[3] = "Marias";

        System.out.println(galletas.length);
        // Llenar el arreglo
        for (int i = 0; i < galletas.length; i++) {
            System.out.print("Galletas " + (i+1) + ": ");
            galletas[i] = leer.nextLine();
        }
        // Imprimir el arreglo
        for (int i = 0; i < galletas.length; i++) {
            System.out.println(galletas[i] + ": $" + precios[i]);
        }
        System.out.println(galletas);

        // Imprimir numero de veces que aparece 18
        for (int i = 0; i < precios.length; i++) {
            if( precios[i]==18){
                numero18++;
            }
        }
        System.out.println("El precio $18 se encontro " + numero18 + " veces");

        // Imprimir numero de veces que aparece el precio 18
        for (int i = 0; i < precios.length; i++) {
            total += precios[i];
        }
        System.out.println("El total es: $" + total);
    }
}
