import java.util.Scanner;
public class PromedioNumeros {
    public static void main(String[] args) throws Exception {
        Scanner leer = new Scanner(System.in);
        double num1, num2, num3, promedio;

        System.out.print("Ingrese el primer numero: ");
        num1 = leer.nextDouble();
        System.out.print("Ingrese el segundo numero: ");
        num2 = leer.nextDouble();
        System.out.print("Ingrese el tercer numero: ");
        num3 = leer.nextDouble();

        promedio = (num1 + num2 + num3)/3;

        System.out.println("El promedio de los 3 numeros es: " + promedio);
    }
}
