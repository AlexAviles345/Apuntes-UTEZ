import java.util.Scanner;
public class SumaArreglos {
    public static void main(String[] args) throws Exception {
        Scanner leer = new Scanner(System.in);
        int filas, columnas;

        //do-while para pedir el numero de filas y columnas
        do{
            System.out.print("Ingrese el numero de filas de los arreglos: ");
            filas = leer.nextInt();
            System.out.print("Ingrese el numero de columnas de los arreglos: ");
            columnas = leer.nextInt();
            if(filas < 3 || columnas < 3){
                System.out.println("La matriz debe ser minimo de 3 x 3");
            }
        }while( filas < 3 || columnas < 3);
        
        //Crear las matrices
        int[][] matrizA = new int[filas][columnas];
        int[][] matrizB = new int[filas][columnas];
        int[][] matrizC = new int[filas][columnas];
        
        //Llenar las matrices A y B
        matrizA = llenarMatriz(filas,columnas);
        matrizB = llenarMatriz(filas,columnas);

        //Sumar las matrices A y B, y los resultados ponerlo en la matriz C
        for(int i = 0; i < matrizA.length; i++){
            for(int j = 0; j < matrizA[i].length; j++){
                matrizC[i][j] = matrizA[i][j] + matrizB[i][j];
            }
        }

        //Imprimir las matrices
        ImprimirMatriz(matrizA, "A");
        ImprimirMatriz(matrizB, "B");
        ImprimirMatriz(matrizC, "C");
    }

    //Metodo para generar los numeros aleatorios
    public static int generaNumAleatorio(int minimo,int maximo){
        return (int)Math.floor(Math.random()*(minimo-(maximo+1))+(maximo+1));
    }

    // Metodo para llenar la matriz con numeros
    public static int[][] llenarMatriz( int filas, int columnas){
        //Define la matriz
        int[][] matriz = new int[filas][columnas];
        //Llena la matriz
        for(int i = 0; i < matriz.length; i++){
            for( int j = 0; j < matriz[i].length; j++){
                matriz[i][j] = generaNumAleatorio(0, 10);
            }
        }
        return matriz;
    }

    //Metodo para imprimir las matrices
    public static void ImprimirMatriz(int[][] matriz, String nombreMatriz){
        //Imprime el nombre de la matriz
        System.out.println("\nMatriz " + nombreMatriz);

        //Imprime toda la matriz
        for(int i = 0; i < matriz.length; i++){
            for(int j = 0; j < matriz[i].length; j++){
                if(matriz[i][j] >= 0 && matriz[i][j] <= 9){
                    System.out.print("  " + matriz[i][j]);
                }
                else if(matriz[i][j] < 0 || matriz[i][j] > 9){
                    System.out.print(" " + matriz[i][j]);
                }
            }
            System.out.println();
        }
    }
}
