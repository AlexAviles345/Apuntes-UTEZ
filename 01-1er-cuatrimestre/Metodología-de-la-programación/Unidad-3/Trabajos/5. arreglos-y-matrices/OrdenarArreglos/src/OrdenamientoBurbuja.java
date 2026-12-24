import java.util.Scanner;
public class OrdenamientoBurbuja {
    public static void main(String[] args) throws Exception {
        //Definir variables
        Scanner leer = new Scanner(System.in);
        int tamañoArreglo;

        //Pedir elementos del arreglo
        System.out.print("Ingrese el numero de elementos del arreglo: ");
        tamañoArreglo = leer.nextInt();

        //Definir arreglo
        int[] arreglo = new int[tamañoArreglo];

        //For para llenar el arreglo con numeros
        for(int i = 0; i < arreglo.length; i++){
            System.out.print("Ingrese el elemento " + (i+1) + ": ");
            arreglo[i] = leer.nextInt();
        }

        //For para imprimir el arreglo desordenado
        System.out.println("\nArreglo desordenado");
        for(int i = 0; i < arreglo.length; i++){
            System.out.print(arreglo[i] + " ");
        }

       //For para ordenar el arreglo
       int cambio;
       for(int i = 0; i < arreglo.length-1; i++){
            for(int j = 0; j < arreglo.length-1; j++){
                if(arreglo[j] > arreglo[j+1]){
                    cambio = arreglo[j];
                    arreglo[j] = arreglo[j+1];
                    arreglo[j+1] = cambio;
                }
            }
       }

       //For para imprimir el arreglo ordenado
       System.out.println("\n\nArreglo ordenado");
       for(int i = 0; i < arreglo.length; i++){
            System.out.print(arreglo[i] + " ");
       }
    }
}
