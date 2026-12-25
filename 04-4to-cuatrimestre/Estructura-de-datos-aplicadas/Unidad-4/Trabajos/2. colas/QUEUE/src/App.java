import java.util.Queue;
import java.util.LinkedList;

public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Hello, World!");

        Queue<String> queue = new LinkedList<>();

        // Agregar elementos a la cola (Queue)
        queue.offer("Cliente 1");
        queue.offer("Cliente 2");
        queue.offer("Cliente 3");

        // Obtener el elemento al frente sin removerlo
        System.out.println("El primer cliente que sera atendido es: " + queue.peek());

        // Eliminar personas en la fila
        while(!queue.isEmpty()){
            queue.poll();
        }

        System.out.println("La cola esta vacia? " + queue.isEmpty());
    }
}
