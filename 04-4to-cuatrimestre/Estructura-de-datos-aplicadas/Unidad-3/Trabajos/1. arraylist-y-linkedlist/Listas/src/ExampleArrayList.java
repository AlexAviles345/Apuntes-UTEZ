import java.util.ArrayList;
import java.util.List;
import java.util.LinkedList;

public class ExampleArrayList {
    public static void main(String[] args) {
        List<String> frutas = new ArrayList<>(); // Arrow function
        //add
        frutas.add("banana");
        frutas.add("fresa");
        frutas.add("manzana");
        frutas.add("mango");
        //print
        System.out.println("Las frutas son: " + frutas);
        for (String fruta : frutas) {
            System.out.println("Fruta: " + fruta);
        }
        frutas.add(1, "sandia");
        System.out.println("Frutas desde agregar sandia: " + frutas);
        //get
        String frutal = frutas.get(2);
        System.out.println("La fruta seleccionada es: " + frutal);
        System.out.println(frutas.size());
        //delete
        frutas.remove(frutas.size()-1);
        System.out.println("Frutas despues de remover el ultimo elemento");
        System.out.println(frutas);
        frutas.remove("sandia");
        System.out.println("Frutas despues de remover otra frutita");
        System.out.println(frutas);
        //pon aqui tus operaciones
        //add, get, insert at index, remove, print
        System.out.println("--------Linkedlist---------");
        List<String> frutasLink = new LinkedList<>(); // Arrow function
        frutasLink.add("Pera");
        frutasLink.add("Manzana");
        frutasLink.add("Guayaba");
        // Todas las frutas
        System.out.println("Todas las frutas: " + frutasLink);
        // Get
        System.out.println("Fruta 3: " + frutasLink.get(2));
        System.out.println("Fruta 1: " + frutasLink.get(0));
        // insert at index
        frutasLink.add(1, "uva");
        System.out.println("Todas las frutas insertando la uva: " + frutasLink);
        // Remove
        frutasLink.remove(0);
        System.out.println("Frutas sin la pera: " + frutasLink);
        // print
        System.out.println("Imprimir todas las frutas: " + frutasLink);
    }
}
