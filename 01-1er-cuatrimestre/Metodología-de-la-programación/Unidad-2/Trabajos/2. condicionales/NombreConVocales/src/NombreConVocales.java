import java.util.Scanner;

public class NombreConVocales {
    public static void main(String[] args) throws Exception {
        //Aqui se declaran las variable
        Scanner leer = new Scanner(System.in);
        char primerLetra, ultimaLetra;
        String nombre, cadena = "";
        boolean tieneVocales = false;
        int edad;

        // Aqui se piden datos al usuario
        System.out.print("Ingresa tu edad: ");
        edad = leer.nextInt();
        leer.nextLine(); //nextLine para eliminar el \n que queda en buffer

        System.out.print("Ingresa tu nombre: ");
        nombre = leer.nextLine();

        //Aqui se obtiene la primera y ultima letra del nombre para comparar
        primerLetra = nombre.toLowerCase().charAt(0);
        ultimaLetra = nombre.toLowerCase().charAt(nombre.length()-1);

        //if para saber si la primera letra es vocal o no
        if(primerLetra == 'a' || primerLetra == 'e' || primerLetra == 'i' || primerLetra == 'o' || primerLetra == 'u'){
            //if para saber si la ultima letra es vocal o no
            if(ultimaLetra == 'a' || ultimaLetra == 'e' || ultimaLetra == 'i' || ultimaLetra == 'o' || ultimaLetra == 'u'){
                tieneVocales = true;
            }
        }

        // Imprime los datos obtenidos al usuario
        System.out.println("\nHola bienvenido " + nombre + ", tu edad es de " +  edad + " años");
        if(tieneVocales){
            cadena = "Tu ";
        }
        else{
            cadena = "Tu no ";
        }
        //Le dice al usuario si su nombre inicia y termina con
        System.out.println(cadena + "eres una de las personas cuyo nombre empieza y termina con vocal");
    }
}
