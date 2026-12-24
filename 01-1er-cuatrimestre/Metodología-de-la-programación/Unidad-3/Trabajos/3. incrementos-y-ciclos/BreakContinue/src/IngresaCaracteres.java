import java.util.Scanner;
public class IngresaCaracteres {
    public static void main(String[] args) throws Exception {
        // Definir variables
        Scanner leer = new Scanner(System.in);
        boolean salir = false;
        String letraString = "";
        int contadorVocales = 0;
        char letraChar;
        
        do{
            // Se le pide una letra al usuario
            System.out.print("Ingrese una letra: ");
            letraString = leer.nextLine().toLowerCase();

            // Si el usuario no escribio salir continua el programa
            if(letraString.equals("salir") ==  false){
                letraChar = letraString.charAt(0);
                // Si la letra apenas ingresada es vocal se incrementa el contador
                if( letraChar == 'a' || letraChar == 'e' || letraChar == 'i' || letraChar == 'o' || letraChar == 'u'){
                    contadorVocales++;
                }
            }
            else{
                salir = true;
            }

        }while(salir == false);

        // Imprime el numero de vocales escritas
        System.out.println("\nUsted a ingresado " + contadorVocales + " vocales");
    }
}
