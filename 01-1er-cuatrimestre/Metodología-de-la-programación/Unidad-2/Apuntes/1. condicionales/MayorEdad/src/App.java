import java.util.Scanner;
public class App {
    public static void main(String[] args) throws Exception {
        Scanner leer = new Scanner(System.in);
        String nombre;
        int edad;
        System.out.println("Dame el nombre: ");
        nombre = leer.nextLine();
        System.out.println("Dame tu edad: ");
        edad = leer.nextInt();
        char caracter;
        int asciCode;
        caracter = nombre.charAt(0); //Obtener el primer caracter del nombre
        asciCode = (int) caracter; //Obtener el codigo asci
        boolean isWoman = true;
        if((edad >= 18 && asciCode == 97 && edad%2 == 0 && isWoman)||(isWoman && asciCode == 101 && edad >= 18)){
            System.out.println("Hola");
        }
        else{
            System.out.println("Adios");
        }

    }
}
