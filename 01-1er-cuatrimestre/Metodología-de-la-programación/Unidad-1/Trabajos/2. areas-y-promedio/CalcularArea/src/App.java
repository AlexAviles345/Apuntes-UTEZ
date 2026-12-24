import java.util.Scanner;

public class App { //Nombre de la clase
    public static void main(String[] args) throws Exception { //Metodo main

        Scanner scanner = new Scanner(System.in);
        double base, altura, area;

        System.out.print("Ingrese la base del rectangulo: ");
        base = scanner.nextDouble(); //leer
        System.out.print("Ingrese la altura del rectangulo: ");
        altura = scanner.nextDouble(); //leer
        
        area = base * altura;

        System.out.println("El area del rectangulo es: " + area + " unidades cuadradas");
    }
}
