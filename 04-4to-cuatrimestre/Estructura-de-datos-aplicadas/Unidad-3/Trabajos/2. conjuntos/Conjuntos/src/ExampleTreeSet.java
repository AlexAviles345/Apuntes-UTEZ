import java.util.TreeSet;
import java.util.Set;

public class ExampleTreeSet {
    public static void main(String[] args) {
        Set<Integer> numbers = new TreeSet<>();
        //Add
        numbers.add(50);
        numbers.add(10);
        numbers.add(15);
        numbers.add(3);
        numbers.add(32);
        numbers.add(10); // Se ignora este elemento duplicado
        // Print
        System.out.println("Los numeros son: " + numbers);
        for (Integer number : numbers) {
            System.out.println("El numero es: " + number);
        }
        // Remove
        numbers.remove(15);
        System.out.println("Elementos despues de eliminar: " + numbers);
    }
}
