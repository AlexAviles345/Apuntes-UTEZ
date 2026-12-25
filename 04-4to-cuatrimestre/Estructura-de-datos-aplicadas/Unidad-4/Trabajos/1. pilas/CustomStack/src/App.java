public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Hello, World!");

        Pila<Integer> pila = new Pila<>(5);
        pila.push(1);
        pila.push(2);
        pila.push(3);
        pila.push(4);
        pila.push(5);

        pila.push(1); // Deberia de mostrar que la pila esta llena y no hacer este push
        System.out.println("Elemento en la cima de la pila: " + pila.peek());
        System.out.println("Eliminando a: " + pila.pop());
        System.out.println("item en la cima de la pila ahora: " + pila.peek());
        while(!pila.isEmpty()){
            System.out.println("Eliminando a: " + pila.pop());
        }
        System.out.println("La pila esta vacia?: " + pila.isEmpty());
    }
}
