import java.util.Scanner;

public class MenuNumeros {
    public static void main(String[] args) throws Exception {
        //Aqui se declaran las variables a usar
        Scanner leer = new Scanner(System.in);
        int opc = 0;
        double num;

        //Se le pide al usuario que escriba un numero
        System.out.print("Ingrese un numero: ");
        num = leer.nextDouble();

        //Se muestra el menu de opciones para el usuario y se lee la opcion que el decida
        System.out.println("\nMENU");
        System.out.println("1. Elevar numero al cuadrado");
        System.out.println("2. Elevar numero al cubo");
        System.out.println("3. Comprobar si es par o impar");
        System.out.print("\nSeleccione una opcion: ");
        opc = leer.nextInt();

        //Switch para hacer acciones dependiendo de lo que haya elegido el usuario
        switch(opc){
            case 1:
                //Si eligio esta opcion, el numero ingresado sera elevado al cuadrado
                System.out.println("\nEl numero " + num + " elevado al cuadrado es : " + Math.pow(num,2));
            break;
            case 2:
                //Si eligio esta opcion, el numero ingresado sera elevado al cubo
                System.out.println("\nEl numero " + num + " elevado al cubo es : " + Math.pow(num,3));
            break;
            case 3: 
                //Si eligio esta opcion, se dirá si el numero ingresado es par o impar
                if(num%2==0){
                    System.out.println("\nEl numero " + num + " es par");
                }
                else{
                    System.out.println("\nEl numero " + num + " es impar");
                }
            break;
            default:
                //En caso de no elegir ninguna opcion valida, se mostrará este mensaje
                System.out.println("Resultado: 0");
        }
    }
}
