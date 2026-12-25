import java.util.Map;
import java.util.TreeMap;

public class ExampleTreeMap {
    public static void main(String[] args) {
        //Sintaxis
        Map<Integer, String> frutas = new TreeMap<>();

        //Add
        frutas.put(3, "coco");
        frutas.put(1, "arandano");
        frutas.put(2, "durazno");

        // print
        System.out.println("Las frutas son: " + frutas);

        // lambda function a partir de java 8
        frutas.forEach((key,value)->{
            System.out.println("El key es: " + key + " El valor es: " + value);
        });

        // Get
        String fruta1 = frutas.get(1);
        System.out.println("fruta: " + fruta1);

        // Remove
        frutas.remove(3);
        System.out.println("Frutas despues de eliminar: " + frutas);
    }
}
