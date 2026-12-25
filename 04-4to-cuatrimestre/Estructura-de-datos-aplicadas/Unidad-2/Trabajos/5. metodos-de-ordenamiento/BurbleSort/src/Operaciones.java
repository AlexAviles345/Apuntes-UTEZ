public class Operaciones {

    public int[] burbleSort(int[] array){
        boolean ordenado; // Esta variable ayuda a saber si ya se ordenó todo el arreglo
        do{
            ordenado = false;
            for (int i = 1; i < array.length; i++) {
                // Se verifica que el elemento actual sea menor que el anterior, si si, entonces se intercambia
                if(array[i-1] > array[i]){
                    int temp = array[i-1]; // Se hace el pivoteo del elemento actual y el anterior
                    array[i-1] = array[i];
                    array[i] = temp;
                    ordenado = true; // Se cambia a true como ya se cambio todo
                }
            }
        }while(ordenado);
        
        return array;
    }
}
