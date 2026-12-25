import java.util.HashMap;
import java.util.Map;
public class ExampleHashMap {
    public static void main(String[] args) throws Exception {
        // Sintaxis
        Map<Integer, String> frutas = new HashMap<>();
        
        // add
        frutas.put(1, "Pera");
        frutas.put(2, "kiwi");
        frutas.put(3, "mango");
        frutas.put(4, "fresa");
        frutas.put(5, "Pera");
        
        // print
        System.out.println("Las frutas son: " + frutas);

        // lambda function a partir de java 8
        frutas.forEach((key,value)->{
            System.out.println("El key es: " + key + " value es: " + value);
        });

        // Get
        String fruta1 = frutas.get(5);
        System.out.println("La fruta es: " + fruta1);

        // Remove
        frutas.remove(5);
        System.out.println("Frutas despues de eliminar la ultima pera: " + frutas);

        // LinkedHashMap tiene la misma sintaxis y metodos
        // TreeMap tiene la misma sintaxis y metodos
    }
}
