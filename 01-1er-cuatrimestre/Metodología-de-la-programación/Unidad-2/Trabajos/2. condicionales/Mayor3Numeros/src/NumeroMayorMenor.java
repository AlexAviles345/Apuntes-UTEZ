import java.util.Scanner;
public class NumeroMayorMenor {
    public static void main(String[] args) throws Exception {
        //Declarar variables
        Scanner leer = new Scanner(System.in);
        int num1, num2, num3;
        String numMayor = "", numMenor = "";

        //Pedir datos al usuario
        System.out.print("Ingrese el primer numero: ");
        num1 = leer.nextInt();

        System.out.print("Ingrese el segundo numero: ");
        num2 = leer.nextInt();

        System.out.print("Ingrese el tercer numero: ");
        num3 = leer.nextInt();

        //ifs para determinar cual es el numero mayor
        if(num1 > num2 && num1 > num3){
            numMayor = "primer";
        }
        else if(num2 > num1 && num2 > num3){
            numMayor = "segundo";
        }
        else if(num3 > num1 && num3 > num2){
            numMayor = "tercer";
        }

        //ifs para determinar cual es el numero menor
        if(num1 < num2 && num1 < num3){
            numMenor = "primer";
        }
        else if(num2 < num1 && num2 < num3){
            numMenor = "segundo";
        }
        else if(num3 < num1 && num3 < num2){
            numMenor = "tercer";
        }

        //Decir al usuario cual es el numero mayor y el menor
        System.out.println("El " + numMayor + " numero es el mayor de los tres: ");
        System.out.println("El " + numMenor + " numero es el menor de los tres");
    }
}

/*
 * if(num1 > num2){
            if(num1 > num3){
                numMayor = "primer";
            }
            else{
                numMayor = "tercer";
            }
        }
        else{
            if(num2 > num3){
                numMayor = "segundo";
            }
            else{
                numMayor = "tercer";
            }
        }
 */
