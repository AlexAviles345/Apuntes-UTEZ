import java.util.Scanner;
public class AreaCirculo {
    public static void main(String[] args) throws Exception {
        Scanner leer = new Scanner(System.in);
        double radio, area;
        final double PI = 3.1416;

        System.out.print("Ingrese el radio del circulo: ");
        radio = leer.nextDouble();

        area = PI * (radio * radio);

        System.out.println("El area del circulo es: " +  area + " unidades cuadradas");
    }
}
