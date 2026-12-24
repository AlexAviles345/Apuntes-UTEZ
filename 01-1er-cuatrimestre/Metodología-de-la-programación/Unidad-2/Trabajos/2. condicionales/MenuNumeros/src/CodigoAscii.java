import java.util.Scanner;
public class CodigoAscii {
    public static void main(String[] args) throws Exception {
        Scanner leer = new Scanner(System.in);
        boolean errorLetra1 = false, errorLetra2 = false;
        String nombre;
        int asciiCode1 = 0, asciiCode2;
        char primeraLetra, segundaLetra;

        System.out.print("Ingresa tu nombre: ");
        nombre = leer.nextLine();

        primeraLetra = nombre.charAt(0);
        segundaLetra = nombre.charAt(nombre.length()-1);
        asciiCode1 = (int) primeraLetra;
        asciiCode2 = (int) segundaLetra;


        for(int i = 48; i <= 57; i++){
            if(asciiCode1 == i){
                errorLetra1 = true;
            }
            if(asciiCode2 == i){
                errorLetra2 = true;
            }
        }

        
        if(errorLetra1 && errorLetra2)
        {
            System.out.println("\nError, tu nombre empieza y termina con numero");
        }
        else{
            System.out.println("\nTu nombre es " + nombre);
            System.out.println("La primera letra es: " + primeraLetra);
            System.out.println("Su codigo ascii es: " + asciiCode1);
        }
    }
}

/*
 * if(errorLetra1)
        {
            System.out.println("Error, tu nombre empieza con numero");
        }
        else if(errorLetra2)
        {
            System.out.println("Error, tu nombre termina con numero");
        }
        else if(errorLetra1 && errorLetra2){
            System.out.println("Error, tu nombre empieza y termina con numero");
        }
        else{
            System.out.println("Tu nombre es " + nombre);
            System.out.println("La primera letra es: " + primeraLetra);
            System.out.println("Su codigo ascii es: " + asciiCode1);
        }
 */
