import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner leer = new Scanner(System.in);
        Ejercicios ejercicios = new Ejercicios();
        int opc;
        // Variables de las opciones
        int num1, num2, tamañoArreglo;
        String cadena, letra;

        do{
            System.out.println("\n----------------");
            System.out.println("      Menu");
            System.out.println("----------------");
            System.out.println("(1) Ejercicio 1: numero n potencia");
            System.out.println("(2) Ejercicio 2: numero de letras");
            System.out.println("(3) Ejercicio 3: longitud cadena");
            System.out.println("(4) Ejercicio 4: suma de pares");
            System.out.println("(5) Salir");
            System.out.print("Seleccione una opcion: ");
            opc = leer.nextInt();

            switch (opc) {
                case 1:

                    System.out.print("\nIngrese el numero base: ");
                    num1 = leer.nextInt();

                    System.out.print("Ingrese su exponente: ");
                    num2 = leer.nextInt();

                    System.out.println("El resultado de " + num1 + "^" + num2 + " es: " + ejercicios.ejercicioUno(num1, num2));
                    break;

                case 2:

                    System.out.print("\nIngrese una cadena: ");
                    cadena = leer.next();

                    System.out.print("Ingrese la letra que desea contar: ");
                    letra = leer.next();

                    System.out.println("Numero de veces que aparece la letra " + letra + ": " + ejercicios.ejercicioDos(cadena, letra.charAt(0)));
                    break;
                
                case 3:

                    System.out.print("\nIngrese una cadena: ");
                    cadena = leer.next();

                    System.out.println("La longitud de la cadena " + cadena + " es: " + ejercicios.ejercicioTres(cadena));

                    break;

                case 4:

                    System.out.print("\nIngresa el numero de elementos del arreglo: ");
                    tamañoArreglo = leer.nextInt();

                    int[] numeros = new int[tamañoArreglo];

                    int i = 0;
                    while( i < tamañoArreglo){ // Se reculectan los numeros para el arreglo
                        System.out.print("Numero " + (i+1) + ": ");
                        numeros[i] = leer.nextInt();
                        i++;
                    }

                    i = 0;
                    System.out.print("\nArreglo: ");
                    while( i < tamañoArreglo){ // Se imprime el arreglo completo
                        System.out.print(numeros[i] + " ");
                        i++;
                    }

                    System.out.println("\nLa suma de los pares es: " + ejercicios.ejercicioCuatro(numeros));

                    break;

                case 5:
                    System.out.println("\nSaliendo del programa uwu...");
                    break;

                default:
                    System.out.println("Opcion incorrecta");
                    break;
            }

        }while(opc != 5);
    }
}
