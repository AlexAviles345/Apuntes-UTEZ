import java.util.Scanner;
public class ImprimirCuadrado {
    public static void main(String[] args) throws Exception {
        // Definir variables
        Scanner leer = new Scanner(System.in);
        int lado = 0;

        // Pedir la medida del lado al usuario
        System.out.print("Ingrese la medida del lado del cuadrado: ");
        lado = leer.nextInt();

        // Si el usuario ingresa un lado menor que 4, no se ejecuta el codigo
        if(lado >= 4){
            for(int i = 0; i < lado; i++){
                for(int j = 0; j < lado; j++){
                    // Imprime espacios en blanco si corresponden al centro del cuadrado
                    if( ( i>0 && i<lado-1 ) && ( j>0 && j<lado-1 ) ){
                        System.out.print(" ");
                    }
                    else{
                        System.out.print("*");
                    }
                }
                System.out.println("");
            }
        }
        else{
            // Mensaje al usuario en caso de ingresar un lado menor que 4
            System.out.println("La medida del cuadrado debe ser minimo 4");
        }
    }
}
