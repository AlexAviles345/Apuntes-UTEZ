import java.util.Random;

public class Operaciones {
    private Random rdn = new Random();

    public void sumarMatrices(){

        /* Se declaran las matrices */
        int[][] arrBi1 = generarMatriz(1);
        int[][] arrBi2 = generarMatriz(2);
        int[][] arrBi3 = new int[3][3];


        /* Se calcula el 3er arreglo sumando los elementos de las matrices anteriores y se imprime directamente */
        System.out.println("\nMatriz 3 (Suma): ");
        for (int i = 0; i < arrBi3.length; i++) {
            for (int j = 0; j < arrBi3[i].length; j++) {
                arrBi3[i][j] = arrBi1[i][j] + arrBi2[i][j];
                System.out.print(arrBi3[i][j] + " ");
            }
            System.out.println();
        }

    }


    public void multiplicarMatrices(){

        /* Se declaran las matrices */
        int[][] arrBi1 = generarMatriz(1);
        int[][] arrBi2 = generarMatriz(2);
        int[][] arrBi3 = new int[3][3];


        /* Se calcula el 3er arreglo sumando los elementos de las matrices anteriores y se imprime directamente */
        System.out.println("\nMatriz 3 (Multiplicacion): ");
        for (int i = 0; i < arrBi3.length; i++) {
            for (int j = 0; j < arrBi3[i].length; j++) {
                arrBi3[i][j] = arrBi1[i][j] * arrBi2[i][j];
                System.out.print(arrBi3[i][j] + " ");
            }
            System.out.println();
        }

    }



    public void sumarDiagonalMatrices(){

        /* Se declaran las matrices */
        int[][] arrBi = generarMatriz(1);

        /* Variables usadas */
        int salto = arrBi[0].length;
        int contador = salto, suma = 0;

        for (int i = 0; i < arrBi.length; i++) {
            for (int j = 0; j < arrBi[i].length; j++) {
                /* Si el contador es igual que el length de la fila, se suma el valor correspondiente y se regresa a 0 el contador */
                if(!(contador < salto)){
                    suma += arrBi[i][j];
                    contador = 0;
                }
                else{
                    /* Solo incrementa el contador si no se ha alcanzado el length de las filas de la matriz */
                    contador++;
                }
            }
        }
        
        System.out.println("\nLa suma de la diagonal principal es: " + suma);

    }


    /* Este metodo lo hice para estar generando las matrices y no poner muchos for */
    public int[][] generarMatriz( int numMatriz ){
        int[][] arrBi = new int[3][3];

        /* Se llenan las matrices con numeros aleatorios del 1 al 9 y se imprimen directamente*/
        System.out.println("\nMatriz " + numMatriz + ":");
        for (int i = 0; i < arrBi.length; i++) {
            for (int j = 0; j < arrBi[i].length; j++) {
                arrBi[i][j] = rdn.nextInt(9)+1;
                System.out.print(arrBi[i][j] + " ");
            }
            System.out.println();
        }

        return arrBi;
    }

}
