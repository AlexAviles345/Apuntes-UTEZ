import java.util.Scanner;

public class Cliente {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Ingresa el lado del cuadrado: ");
        double lado = scanner.nextDouble();

        // Usar ClienteAdapter como wrapper adicional
        System.out.println("--- Usando ClienteAdapter como wrapper ---");
        ClienteCalculadora clienteWrapper = new ClienteAdapter(new AreaCuadrado(lado));
        System.out.println("Área de cuadrado de 10 pulgadas: " + (clienteWrapper.calcular()) + " cm²");



        System.out.println("Ingresa la medida de la base: ");
        double base = scanner.nextDouble();

        System.out.println("Ingresa la medida de la altura: ");
        double altura = scanner.nextDouble();

        ClienteCalculadora clienteWrapper2 = new ClienteAdapter(new AreaTriangulo(base, altura));
        System.out.println("Área del triangulo de 10 pulgadas: " + (clienteWrapper.calcular()) + " cm²");

    }
}
