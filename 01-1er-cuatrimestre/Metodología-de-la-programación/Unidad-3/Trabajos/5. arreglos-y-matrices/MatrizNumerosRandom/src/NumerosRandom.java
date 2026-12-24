import java.util.Scanner;
public class NumerosRandom {
    public static void main(String[] args) throws Exception {
        // Definir varibles
        Scanner leer = new Scanner(System.in);
        int filas, columnas;

        // Pedir numero de filas
        System.out.print("Numero de filas de la matriz: ");
        filas = leer.nextInt();

        // Pedir numero de columnas
        System.out.print("Numero de columnas de la matriz: ");
        columnas = leer.nextInt();
        System.out.println();

        // Definir la matriz
        int[][] matriz = new int[filas][columnas];

        // Llenar la matriz con numeros aleatorios
        for(int i = 0; i < matriz.length; i++){
            for(int j = 0; j < matriz[i].length; j++){
                matriz[i][j] = generaNumAleatorio(0, 10);
            }
        }

        // Imprimir la matriz
        for(int i = 0; i < matriz.length; i++){
            for(int j = 0; j < matriz[i].length; j++){
                if(matriz[i][j] != 10){
                    System.out.print("  " + matriz[i][j]);
                }
                else{
                    System.out.print(" " + matriz[i][j]);
                }
            }
            System.out.println();
        }

    }

    // Metodo para generar numeros aleatorios
    public static int generaNumAleatorio(int minimo,int maximo){

        return (int)Math.floor(Math.random()*(minimo-(maximo+1))+(maximo+1));
         
    }
}
