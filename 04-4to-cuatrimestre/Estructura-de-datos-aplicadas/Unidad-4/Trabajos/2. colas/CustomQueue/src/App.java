public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Hello, World!");

        Queue<Integer> queue = new Queue<>(5);

        queue.offer(10);
        queue.offer(20);
        queue.offer(30);
        queue.offer(40);
        queue.offer(50);

        queue.poll();
        queue.poll();
        System.out.println("Primer elemento en la queue: " + queue.peak());
        queue.offer(60);
        queue.offer(70);

        System.out.println("Primer elemento en la queue: " + queue.peak());
        
        /* queue.offer(60);
        System.out.println("Primer elemento en la queue: " + queue.peak());
        System.out.println("La queue esta vacia? " + queue.isEmpty());

        while (!queue.isEmpty()) {
            System.out.println("Desencolando a: " + queue.poll());
        }
        System.out.println("La queue esta vacia? " + queue.isEmpty());
         */

    }
}
