import java.util.List;

public class Utils{
    
    public void separarParesImpares(List<Integer> numeros){
        // Se crean las pilas y colas que contendran los pares e impares
        Queue<Integer> cola = new Queue<>(numeros.size());
        Stack<Integer> pila = new Stack<>(numeros.size());

        // Se recorre la lista clasificando los items
        while(!numeros.isEmpty()){
            if(numeros.get(0) % 2 == 0){
                cola.offer(numeros.get(0));
            } else {
                pila.push(numeros.get(0));
            }
            numeros.remove(0); // Se remueve el primer item que ya se ocupo y se recorre la lista
        }

        // Se imprime la cola
        System.out.print("Cola: ");
        while (!cola.isEmpty()) {
            System.out.print(cola.poll() + ", ");
        }

        // Se imprime la pila
        System.out.print("\nPila: ");
        while (!pila.isEmpty()) {
            System.out.print(pila.pop() + ", ");
        }
    }

}