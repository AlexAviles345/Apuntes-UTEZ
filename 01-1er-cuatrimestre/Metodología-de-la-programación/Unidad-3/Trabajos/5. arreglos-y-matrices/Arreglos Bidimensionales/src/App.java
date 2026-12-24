import java.util.Scanner;
public class App {
    public static void main(String[] args) throws Exception {
        //Declarar variables
        Scanner leer = new Scanner(System.in);
        int[][] matriz = new int[4][4];

        //Ciclos para ir pidiendo cada posicion en el arreglo bidimensional
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.print("Ingrese el valor del arreglo en la posicion " + i + ", " + j + ": ");
                matriz[i][j] = leer.nextInt();
            }
        }
        System.out.println();

        //Ciclos para imprimir el arreglo bidimensional
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                if(matriz[i][j] < 10){ // En caso de ser menor que 10, acomoda el numero en una mejor posicion
                    System.out.print(" ");
                }
                System.out.print(matriz[i][j] + " ");
            }
            System.out.println();
        }
    }
}
