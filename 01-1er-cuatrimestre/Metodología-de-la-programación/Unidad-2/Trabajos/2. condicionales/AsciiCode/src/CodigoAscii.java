import java.util.Scanner;
public class CodigoAscii {
    public static void main(String[] args) throws Exception {

        //Se define las variables a usar
        Scanner leer = new Scanner(System.in);
        String nombre;
        int asciiCode1, asciiCode2;
        char primeraLetra, segundaLetra;

        //Se le pide el nombre al usuario
        System.out.print("Ingresa tu nombre: ");
        nombre = leer.nextLine();

        //Se obtiene el primer y ultimo caracter del nombre
        primeraLetra = nombre.charAt(0);
        segundaLetra = nombre.charAt(nombre.length()-1);
        //Se transforma a codigo ascii el primer y ultimo caracter
        asciiCode1 = (int) primeraLetra;
        asciiCode2 = (int) segundaLetra;

        //if para imprimir error si el nombre empieza y termina con un numero
        if((asciiCode1>=48 && asciiCode1<=57)&&(asciiCode2>=48 && asciiCode2<=57))
        {
            System.out.println("\nError, tu nombre empieza y termina con numero");
        }
        //Si el nombre no inicia y termina con numero, muestra la primera letra del numero y su codigo en ascii
        else{
            System.out.println("\nTu nombre es " + nombre);
            System.out.println("La primera letra es: " + primeraLetra);
            System.out.println("Su codigo ascii es: " + asciiCode1);
        }
    }
}

