import java.util.Scanner;
public class HorasTrabajadas {
    public static void main(String[] args) throws Exception {
        //Definir variables a usar
        Scanner leer = new Scanner(System.in);
        int horasTrabajadas;
        double sueldoSemanal;

        //Pedirle datos al usuario
        System.out.print("Ingrese el numero de horas trabajadas a la semana (7 dias): ");
        horasTrabajadas = leer.nextInt();

        //If en caso de que haya trabajado horas extras
        if(horasTrabajadas > 56){
            sueldoSemanal = (56 * 20) + (horasTrabajadas - 56) * 25;
        }
        //If en caso de que haya trabajado igual o menor que el minimo de horas a trabajar
        else{
            sueldoSemanal = horasTrabajadas * 20;
        }

        //Imprimir el sueldo semanal del usuario
        System.out.println("Tu sueldo semanal es de: $" +  sueldoSemanal);
    }
}
