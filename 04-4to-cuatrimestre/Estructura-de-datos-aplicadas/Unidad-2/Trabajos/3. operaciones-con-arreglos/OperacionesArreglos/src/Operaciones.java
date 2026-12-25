import java.util.Arrays;
import java.util.Random;

public class Operaciones {
    Random random = new Random();

    public int[] productoEscalar( int tamañoArreglo ){
        int[] arr1 = new int[tamañoArreglo];
        int[] arr2 = new int[tamañoArreglo];
        int[] arrFinal = new int[tamañoArreglo];

        // Se llenan los dos primeros arreglos de numeros random del 1 al 10
        for (int i = 0; i < tamañoArreglo; i++) {
            arr1[i] = random.nextInt(10)+1;
            arr2[i] = random.nextInt(10)+1;
        }

        // Se imprimen los arreglos
        System.out.println("Arreglo 1: " + Arrays.toString(arr1));
        System.out.println("Arreglo 2: " + Arrays.toString(arr2));

        // Se hace la suma escalar de los dos arreglos anteriores
        for (int i = 0; i < tamañoArreglo; i++) {
            arrFinal[i] = arr1[i] + arr2[i];
        }

        return arrFinal;
    }

    public int[] concatenarArreglo( int tamañoArreglo){
        int[] arr1 = new int[tamañoArreglo];
        int[] arr2 = new int[tamañoArreglo];
        int[] arrFinal = new int[tamañoArreglo*2];

        // Se llenan los dos primeros arreglos de numeros random del 1 al 10
        for (int i = 0; i < tamañoArreglo; i++) {
            arr1[i] = random.nextInt(10)+1;
            arr2[i] = random.nextInt(10)+1;
        } 

        // Se imprimen los arreglos
        System.out.println("Arreglo 1: " + Arrays.toString(arr1));
        System.out.println("Arreglo 2: " + Arrays.toString(arr2));

        // Se llena el arreglo final
        for (int i = 0; i < arrFinal.length; i++) {
            if(i >= arr1.length ){ 
                // En una posicion mayor del primer arreglo, se reinicia la cuenat y se ponen los elementos del primer arreglo
                int apoyo = i - arr1.length;
                arrFinal[i] = arr2[apoyo];
            }
            else{
                // Si la posicion son validas dentro del primer arreglo, se pone tal cual
                arrFinal[i] = arr1[i];
            }
        }

        return arrFinal;
    }

    public int[] eliminarDuplicados(){
        int[] array = {1, 2, 2, 3, 4, 5}; //arreglo original
        String posicionesEliminadas = "";
    
        System.out.println("Arreglo propuesto: " + Arrays.toString(array));
    
        // Se buscan las posiciones repetidas que deben ser eliminadas
        for (int i = 0; i < array.length; i++) {
            if(!(i+1 > array.length-1)){
                if(array[i] == array[i+1])
                    posicionesEliminadas += i + "-";
            }
        }
    
        // ESTO LO HICE PARA NO TENER QUE UTILIZAR LISTAS
        // Se elimina la ultima posicion que tiene "-" para poder utilizar split
        if(!posicionesEliminadas.equals("")) 
            posicionesEliminadas = posicionesEliminadas.substring(0, posicionesEliminadas.length()-1);
    
        // Se obtiene un arreglo con las posiciones que deben ser eliminadas
        String[] eliminar = posicionesEliminadas.split("-");
        int contadorE = 0, contadorN = 0;
        int[] nuevoArray = new int[array.length - eliminar.length];
    

        for (int i = 0; i < array.length; i++) {
            // Si no se acaba el arreglo de eliminar y si la posicion del primer arreglo corresponde a los anotados en el de eliminar
            if(contadorE < eliminar.length && i == Integer.parseInt(eliminar[contadorE])){
                contadorE++;
            } else {
                // Si no coincide, solo se pasa los elementos del anterior arreglo al nuevo
                nuevoArray[contadorN] = array[i];
                contadorN++;
            }
        }
    
        return nuevoArray;
    }    

}