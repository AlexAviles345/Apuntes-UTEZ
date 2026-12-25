public class Utils {

    public void invertirCola(Queue<Integer> cola){
        Stack<Integer> pila = new Stack<>(cola.arrlength);

        // Se almacena en la pila los elementos de la cola
        for (int i = 0; i < cola.arrlength; i++) {
            pila.push(cola.poll());
        }

        // Se vuelven a insertar los elementos seleccionados
        while(!pila.isEmpty()) {
            cola.offer(pila.pop());
        }

        // Se imprime la cola ya ordenada
        while(!cola.isEmpty()) {
            System.out.print(cola.poll() + ", ");
        }

    }

}
