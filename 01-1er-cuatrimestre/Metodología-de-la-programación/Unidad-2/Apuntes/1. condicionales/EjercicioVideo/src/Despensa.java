import java.util.Scanner;
public class Despensa {
    public static void main(String[] args) throws Exception {
        //Definir variables
        Scanner leer = new Scanner(System.in);
        int categoria;
        double sueldo = 0;

        //Menu para el usuario
        System.out.println("MENU");
        System.out.println("1.- Repositor");
        System.out.println("2.- Cajero");
        System.out.println("3.- Repositor\n");

        System.out.print("Que puesto desempeña usted?: ");
        categoria = leer.nextInt();
        
        if(categoria == 1){
            sueldo = 15890 + 15890 * 0.10;
        }
        else if(categoria == 2){
            sueldo = 25630.89;
        }
        else if(categoria == 3){
            sueldo = 35560.20 - 35560.20 * 0.11;
        }
        else{
            System.out.println("Opcion no valida");
        }
        
        if(categoria == 1 || categoria == 2 || categoria == 3){
            System.out.println("Tu sueldo es: $" + sueldo);System.out.println("Tu sueldo es: $" + sueldo);
        }
    }
}
