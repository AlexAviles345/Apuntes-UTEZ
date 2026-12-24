import java.util.Scanner;
public class Porcentaje {
    public static void main(String[] args) throws Exception {
        Scanner leer = new Scanner(System.in);
        char sexo;
        double porcentajeH, porcentajeM;
        int numH = 0, numM = 0, edad;

        //Menu para el usuario
        System.out.println("GENEROS");
        System.out.println("H ---> hombre");
        System.out.println("M ---> mujer");

        int i = 0;
        //ciclo while para pedir a 4 personas su genero
        while(i < 4){
            System.out.print("\nPersona " + (i + 1) + ", ingrese su edad: ");
            edad = leer.nextInt();
            leer.nextLine(); //nextLine para borrar el \n que se quedó en buffer
            //if para que no se ejecute bien el programa en caso de ser menor de edad
            if(edad >= 18){
                System.out.print("Persona " + (i + 1) + ", ingrese su genero: ");
                sexo = leer.nextLine().toLowerCase().charAt(0);
                //If de si el valor obtenido es "h", se incrementa el contador de hombres
                if(sexo == 'h'){
                    numH++;
                }
                //If de si el valor obtenido es "m", se incrementa el contador de mujeres
                else if(sexo == 'm'){
                    numM++;
                }
                i++;
            }
            //Si es menor a 18, imprime una advertencia y vuelve a pedir edad a la persona
            else{
                System.out.println("Usted debe ser mayor de edad");
            }
        }

        //calculo de los porcentajes
        porcentajeH = (numH * 100)/4;
        porcentajeM = (numM * 100)/4;

        //imprime los porcentajes al usuario
        System.out.println("\nPorcentaje hombres: %" + porcentajeH);
        System.out.println("Porcentaje mujeres: %" + porcentajeM);
        
    }
}
