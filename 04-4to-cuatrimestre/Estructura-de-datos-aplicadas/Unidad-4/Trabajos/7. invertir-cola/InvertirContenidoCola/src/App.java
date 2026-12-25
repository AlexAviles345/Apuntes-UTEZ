public class App {
    public static void main(String[] args) throws Exception {
        Utils util = new Utils();

        Queue cola = new Queue<>(3);
        cola.offer(10);
        cola.offer(20);
        cola.offer(30);

        // Se imprime la cola desordenada
        System.out.print("Cola inicial: ");
        while(!cola.isEmpty()) {
            System.out.print(cola.poll() + ", ");
        }
        System.out.println("\n");

        cola.offer(10);
        cola.offer(20);
        cola.offer(30);

        System.out.print("Cola invertida: ");
        util.invertirCola(cola);

    }
}
