public class Operaciones {

    public int[] insertionSort(int[] array){
        int sorted = 0;
        for (int i = 0; i < array.length; i++) {
            int extract = array[i]; // Se extrae el numero que siempre se va a estar recorriendo
            sorted = i; // Aqui se lleva el contador de la siguiente posicion a comparar
            for (int j = i; j >= 0 ; j--) {
                if (array[j] > extract){
                    int temp = array[j]; // Se hace el pivoteo
                    array[j] = extract;
                    array[sorted] = temp;
                    sorted--; // Se disminuye el contador por que ahora se compara una posicion atras
                }
            }
        }
        return array;
    }
}