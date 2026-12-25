public class App {
    public static void main(String[] args) throws Exception {
        Queue<Integer> queue = new Queue<>(5);

        queue.offer(10);
        queue.offer(20);
        queue.offer(30);
        queue.offer(40);
        queue.offer(50);

        while (!queue.isEmpty()) {
            System.out.println("Desencolando a: " + queue.poll());
        }

        queue.offer(10);
        queue.offer(20);
        queue.offer(30);
        queue.offer(40);
        queue.offer(50);

        queue.rotar(2);
        System.out.println("Se rotan los elementos 2 posiciones");

        while (!queue.isEmpty()) {
            System.out.println("Desencolando a: " + queue.poll());
        }
    }
}
