import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner leer = new Scanner(System.in);
        String palabra = "";

        System.out.print("Ingrese una palabra: ");
        palabra = leer.nextLine();

        System.out.println("\n" + palabra + " es palindromo? = " + esPalindromo(palabra));
    }

    public static boolean esPalindromo(String palabra){
        // Se crean la pila y la cola con la misma capacidad
        Queue<Character> queue = new Queue<>(palabra.length());
        Pila<Character> stack = new Pila<>(palabra.length());
        char caracter;
        boolean palindromo = true;

        // Se llenan la pila y la cola de caracteres
        int contador = 0;
        while (!queue.isFull() && !stack.isFull()) {
            caracter = palabra.charAt(contador); // Se obtiene el caracter de la posicion en la que va

            stack.push(caracter);
            queue.offer(caracter);

            contador++;
        }

        // Se  extraen todos los caracteres la pila y la cola para ser comparados
        while (!queue.isEmpty() && !stack.isEmpty()) {
            if(queue.poll() != stack.pop()){ // Si un solo elemento no es igual, devuelve true
                palindromo = false;
            }
        }

        return palindromo;
    }
}
