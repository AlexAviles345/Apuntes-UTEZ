public class App {
    public static void main(String[] args) throws Exception {
        Utils util = new Utils();

        // Se inicializan la pila y la cola
        Stack pila = new Stack<>(4);
        Queue cola = new Queue<>(4);

        // Se agregan los elementos a la pila
        pila.push(4);
        pila.push(3);
        pila.push(2);
        pila.push(1);

        // Se agregan los elementos a la cola
        cola.offer(10);
        cola.offer(20);
        cola.offer(30);
        cola.offer(40);

        // Hacer la combinacion e imprimir el resultado
        util.intercalarPilaCola(pila, cola);

    }
}
