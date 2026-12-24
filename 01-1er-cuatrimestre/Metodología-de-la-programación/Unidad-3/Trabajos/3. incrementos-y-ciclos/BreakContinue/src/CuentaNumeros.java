import java.util.Scanner;
public class CuentaNumeros {
    public static void main(String[] args) throws Exception {
        // Definir variables
        Scanner leer = new Scanner(System.in);
        String cadena;
        int contadorNumeros = 0, caracter;
        
        // Se le pide la cadena al usuario
        System.out.print("\nIngrese una cadena: ");
        cadena = leer.nextLine();

        // for para recorrer la cadena en busca de numeros
        for(int i = 0; i < cadena.length(); i++){
            caracter = (int) cadena.charAt(i);
            // Si la posicion en la cadena corresponde a un numero, se incrementa el contador
            if( caracter >= 48 && caracter <= 57 ){
                contadorNumeros++;
            }
        }
        // Imprime lacantidad de numeros
        System.out.println("La cadena " + cadena + " tiene " + contadorNumeros + " numeros");
    }
}
