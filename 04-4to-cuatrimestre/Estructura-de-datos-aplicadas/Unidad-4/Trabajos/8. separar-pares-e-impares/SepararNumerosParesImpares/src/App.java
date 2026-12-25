import java.util.ArrayList;
import java.util.List;

public class App {
    public static void main(String[] args) throws Exception {
        Utils util = new Utils();
        // Se crea la lista con numeros
        List<Integer> numeros = new ArrayList<>();
        numeros.add(10);
        numeros.add(15);
        numeros.add(20);
        numeros.add(25);
        numeros.add(30);

        // Se imprime esa lista
        System.out.print("Entrada: ");
        for (int i = 0; i < numeros.size(); i++) {
            System.out.print(numeros.get(i) + ", ");
        }
        System.out.println("");

        // Se buscan catalogan los valores popr par e impar usando el metodo de la clase Utils
        util.separarParesImpares(numeros);

    }
}
