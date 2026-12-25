import java.util.Set;
import java.util.LinkedHashSet;

public class ExampleLinkedHashSet {
    public static void main(String[] args) {
        Set<String> animales = new LinkedHashSet<>();
        // Puede servir para almacenar algun historial, donde importa el orden
        // add
        animales.add("perro");
        animales.add("gorila");
        animales.add("iguana");
        animales.add("aguila");
        animales.add("perro");
        // print
        System.out.println("Los animalitos son: " + animales);
        for (String animal : animales) {
            System.out.println("El animal es: " + animal + " ");
        }
        boolean existAguila = animales.contains("aguila");
        System.out.println("Existe un aguila dentro del set? " + existAguila);
        // Remove
        animales.remove("gorila");
        System.out.println("Animales despues de eliminar: " + animales);
    }
}
