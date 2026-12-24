import java.util.Scanner;
public class Meses {
    public static void main(String[] args) throws Exception {
        Scanner leer = new Scanner(System.in);
        int num, numDias = 0;
        String mes = "";
        boolean errorNumDias = false;

        System.out.print("Ingrese un numero entre 1 y 12: ");
        num = leer.nextInt();

        switch(num){
            case 1:
                mes = "Enero";
                numDias = 31;
                break;
            case 2:
                mes = "Febrero";
                numDias = 28;
                break;
            case 3:
                mes = "Marzo";
                numDias = 31;
                break;
            case 4:
                mes = "Abril";
                numDias = 30;
                break;
            case 5:
                mes = "Mayo";
                numDias = 31;
                break;
            case 6:
                mes = "Junio";
                numDias = 30;
                break;
            case 7:
                mes = "Julio";
                numDias = 31;
                break;
            case 8:
                mes = "Agosto";
                numDias = 31;
                break;
            case 9:
                mes = "Septiembre";
                numDias = 30;
                break;
            case 10:
                mes = "Octubre";
                numDias = 31;
                break;
            case 11:
                mes = "Noviembre";
                numDias = 30;
                break;
            case 12:
                mes = "Diciembre";
                numDias = 31;
                break;
            default:
                errorNumDias = true;
                System.out.println("\nError, el numero introducido no está entre 1 y 12");
        }

        if(errorNumDias == false){
            System.out.println("\nEl numero introducido si está entre 1 y 12");
            System.out.println("El mes elegido es: " + mes);
            System.out.println("Este mes tiene " + numDias + " dias");
        }
    }
}
