import java.util.Arrays;

public class Operaciones {
    public int[] quickSort(int[] array, int inicio, int fin) {
        // Se divide en dos partes y se ordena cada una por separado usando recursividad
        if (inicio < fin) {
            // Se obtiene el index donde quedo el pivote
            int indexParticion = particion(array, inicio, fin);
            quickSort(array, inicio, indexParticion - 1);
            quickSort(array, indexParticion + 1, fin);
        }
        return array;
    }

    public int particion(int[] array, int inicio, int fin) {
        int pivote = array[fin];
        int i = inicio - 1; // indice el numero menor

        for (int j = inicio; j < fin; j++) {
            if (array[j] <= pivote) {
                // intercambio o pivoteo
                i++;
                int temp = array[i];
                array[i] = array[j];
                array[j] = temp;
            }
        }
        // Aqui se coloca de manera correcta el pivote y se regresa la posicion a donde
        // quedo el pivote
        int temp = array[i + 1];
        array[i + 1] = array[fin];
        array[fin] = temp;
        return i + 1;
    }
}