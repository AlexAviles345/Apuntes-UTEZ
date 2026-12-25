import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner leer = new Scanner(System.in);
        String frase = "";

        System.out.print("Ingrese una frase: ");
        frase = leer.nextLine();

        System.out.println("\nFrase invertida = " + invertirFrase(frase));
    }

    public static String invertirFrase(String frase){
        String[] palabras = frase.split(" "); // Se divide la frase en palabras y se guarda en un arreglo
        Pila<String> stack = new Pila<>(palabras.length); //Se inicializa la pila de tamaño igual al arreglo
        String fraseInvertida = "";

        // Se pasa cada elemento del arreglo a la pila
        int contador = 0;
        while (!stack.isFull()) {
            stack.push(palabras[contador]);
            contador++;
        }

        // Se va formando la frase de manera invertida
        while (!stack.isEmpty()) {
            fraseInvertida += stack.pop() + " ";
        }

        return fraseInvertida;
        
    }
}
