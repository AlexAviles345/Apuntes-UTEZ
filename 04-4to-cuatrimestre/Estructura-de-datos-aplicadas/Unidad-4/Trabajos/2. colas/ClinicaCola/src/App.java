import java.util.Queue;
import java.util.LinkedList;

public class App {
    public static void main(String[] args) throws Exception {
        // Se inicializa la cola
        Queue<String> cola = new LinkedList<>();

        // Se le agregan elementos a la cola
        cola.offer("Paciente 1");
        cola.offer("Paciente 2");
        cola.offer("Paciente 3");
        cola.offer("Paciente 4");

        while (!cola.isEmpty()) {
            
            // Se imprime cual se esta atendiendo y se borra
            System.out.println("\nSe esta atendiendo a " + cola.poll());
            if(!cola.isEmpty()){
                // Solo se imprime el actual en la cola
                System.out.println("El siguiente paciente es " + cola.peek());
            }
            else{
                // Si no hay mas elementos, imprime que no hay nada
                System.out.println("Ya no hay pacientes en espera");
            }
            
            // Se imprime la cola
            System.out.println("Cola: " + cola);
            
        }
    }
    
}
