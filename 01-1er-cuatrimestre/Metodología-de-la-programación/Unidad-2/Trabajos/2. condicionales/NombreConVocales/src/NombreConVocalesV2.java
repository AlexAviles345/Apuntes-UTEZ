import java.util.Scanner;
public class NombreConVocalesV2 {
    public static void main(String[] args) throws Exception {
        //Aqui se declaran lasvariable
        Scanner leer = new Scanner(System.in);
        char[] vocales = {'a', 'e', 'i', 'o', 'u'};
        String nombre;
        boolean tieneVocales = false;
        int edad;

        // Pedir datos al usuario
        System.out.print("Ingresa tu edad: ");
        edad = leer.nextInt();
        leer.nextLine();

        System.out.print("Ingresa tu nombre: ");
        nombre = leer.nextLine();

        //for para verificar si la primera letra es vocal
        for(int i = 0; i < vocales.length; i++){
            if(nombre.toLowerCase().charAt(0) == vocales[i]){
                 //for para verificar si la ultima letra es vocal
                for(int e = 0; e < vocales.length; e++){
                    if(nombre.toLowerCase().charAt(nombre.length()-1) == vocales[e]){
                        tieneVocales = true;
                        break;
                    }
                }
            }
        }

        //Se imprimen los mensajes para el usuario
        System.out.println("\nHola bienvenido " +  nombre + ", tu edad es de " +  edad + " años");
        if(tieneVocales){
            System.out.println("Tu eres una de las personas cuyo nombre empieza y termina con vocal");
        }
        else{
            System.out.println("Tu no eres una de las personas cuyo nombre empieza y termina con vocal");
        }
    }
}

/*
 * for(int i = 0; i < vocales.length(); i++){
            if(nombre.charAt(0) == vocales[i]){
                for(int e = 0; e < vocales.length(); e++){
                    if(nombre.charAt(vocales.length()-1) == vocales[i]){
                        break;
                    }
                }
            }
        }
 */