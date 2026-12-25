import java.util.ArrayList;
import java.util.List;

public class Utils{

    public void intercalarPilaCola(Stack<Integer> pila, Queue<Integer> cola){
        List<Integer> lista = new ArrayList<>(); // Lista que contendra los numeros

        // Determinar el tamanio de la pila y la cola
        int tamanioPila = pila.capacidad, tamanioCola = cola.arrLength;
        int iteracciones = 0;

        // Aqui se determina cuantas veces se va a iterar
        if(tamanioPila > tamanioCola){
            iteracciones = tamanioPila;
        }
        else {
            iteracciones = tamanioCola;
        }

        // Se itera agregando los elementos a la lista
        for (int i = 0; i < iteracciones; i++) {
            if( i < tamanioPila ) {
                lista.add(pila.pop()); // Primero se toma un elemento de la cola
            }

            if( i < tamanioCola ) {
                lista.add(cola.poll()); // Luego se toma un elemento de la cola
            }
        }

        // Se imprime la lista
        System.out.println("Resultado: " + lista);
    }

}
