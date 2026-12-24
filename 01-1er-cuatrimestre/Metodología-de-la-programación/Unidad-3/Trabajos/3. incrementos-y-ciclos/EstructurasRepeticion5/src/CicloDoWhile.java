import java.util.Scanner;
public class CicloDoWhile {
    public static void main(String[] args) throws Exception {
        //Definir variables
        Scanner leer = new Scanner(System.in);
        int numAdivinar = 10;
        int numIngresado;

        System.out.println("ADIVINE UN NUMERO");
        do{
            System.out.print("Ingrese el numero: ");
            numIngresado = leer.nextInt();
            //Si el numero el numero ingresado no es igual al que se adivina, se repite el ciclo
        }while(numIngresado != numAdivinar);

        // Le dice al usuario que a adivinado el numero
        System.out.println("Adivinaste el numero, era " +  numAdivinar);
    }
}
