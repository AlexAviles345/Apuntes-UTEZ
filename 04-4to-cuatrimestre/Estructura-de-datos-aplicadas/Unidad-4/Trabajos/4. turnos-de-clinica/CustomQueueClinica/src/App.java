public class App {
    public static void main(String[] args) throws Exception {
        // Se inicializa la cola customizada
        Queue<String> queue = new Queue<>(5);

        // Se le agregan elementos a la cola
        queue.offer("Paciente 1");
        queue.offer("Paciente 2");
        queue.offer("Paciente 3");
        queue.offer("Paciente 4");
        queue.offer("Paciente 5");

        while (!queue.isEmpty()) {
            // Se imprime cual se esta atendiendo y se borra
            System.out.println("\nSe esta atendiendo a " + queue.poll());
            if (!queue.isEmpty()) {
                // Solo se imprime el actual en la cola
                System.out.println("El siguiente paciente es " + queue.peak());
            } else {
                // Si no hay mas elementos, imprime que no hay nada
                System.out.println("Ya no hay pacientes en espera");
            }
            // Se imprime la cola
            System.out.println("Cola: " + mostrarEstadoQueue(queue));
        }
    }

    public static String mostrarEstadoQueue(Queue cola){
        // Se hace una nueva Queue para contener el estado de la cola
        Queue<String> queue = new Queue<>(cola.arrLength);
        String cadena = "";

        //While para imprimir el estado
        while (!cola.isEmpty()) {
            queue.offer(cola.peak() + "");
            cadena += cola.poll() + " -> ";
        }

        //While para volver a construir el queue
        while (!queue.isEmpty()) {
            cola.offer(queue.poll());
        }

        return cadena;
    }
}
