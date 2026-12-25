import java.util.Stack;

public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Hello, World!");

        Stack<String> stack = new Stack<>();

        // Agregar elementos a nuestra pila
        stack.push("plato 1");
        stack.push("plato 2");
        stack.push("plato 3");

        // Obtener el elemento superior sin removerlo
        System.out.println("Primer plato: " + stack.peek());

        // Eliminar elementos del stack
        while (!stack.isEmpty()) {
            stack.pop();
        }

        System.out.println("La pila esta vacia?: " + stack.isEmpty());
    }
}
