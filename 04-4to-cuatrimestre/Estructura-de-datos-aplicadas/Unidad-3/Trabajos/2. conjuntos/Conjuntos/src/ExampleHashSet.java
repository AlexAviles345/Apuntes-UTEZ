import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class ExampleHashSet {
    public static void main(String[] args) throws Exception {
        Set<String> fruits = new HashSet<>();
        //add
        fruits.add("guanabana");
        fruits.add("manzana");
        fruits.add("pera");
        fruits.add("guayaba");
        fruits.add("sandia");
        fruits.add("manzana");
        // print
        System.out.println("Las frutas son: " + fruits);
        for (String fruta: fruits) {
            System.out.print("Fruta: " + fruta + "");
        }
        boolean exist = fruits.contains("uva");
        System.out.println("Existe la uva? " + exist);
        // Remove
        fruits.remove("pera");
        System.out.println("Frutas despues de eliminar: " + fruits);
        List<String> listFruits = new ArrayList<>(fruits); // Para acceder por indice se puede hacer esto, pero cuesta recursos
        System.out.println("Elemento: " + listFruits.get(1));
    }
}
