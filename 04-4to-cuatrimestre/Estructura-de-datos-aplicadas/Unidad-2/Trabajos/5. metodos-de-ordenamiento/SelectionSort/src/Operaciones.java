public class Operaciones {

    public int[] selectionSort(int[] array){
        // Unsorted es el valor minimo a comparar
        int unsorted, unsortedIndex = 0, i = 0;
        while(i <= array.length-1){
            unsorted = array[i]; // Se declara el primer index no clasificado como unsorted, guardando su valor y index
            unsortedIndex = i;
            for (int j = i; j < array.length; j++) {
                if(array[j] < unsorted){
                    unsorted = array[j]; // Aqui se busca el numero que sea menor que el unsorted y se guarda su indice y valor si se encuentra
                    unsortedIndex = j;
                }
            }

            // Se hace el pivoteo intercambiando los valores
            int temp = array[unsortedIndex];
            array[unsortedIndex] = array[i];
            array[i] = unsorted;
            i++; // Se incrementa i porque ese elemento ya esta ordenado
        }
        return array;
    }
}
