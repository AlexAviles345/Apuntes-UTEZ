import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner scan = new Scanner(System.in);
        Operaciones operacion = new Operaciones();

        System.out.print("Ingresa una palabra: ");
        String palabra = scan.nextLine();

        System.out.println("Invertir recursivo: " + operacion.invertir(palabra));
        System.out.println("Invertir iterativo: " + operacion.invertirItera(palabra));
    }
}


