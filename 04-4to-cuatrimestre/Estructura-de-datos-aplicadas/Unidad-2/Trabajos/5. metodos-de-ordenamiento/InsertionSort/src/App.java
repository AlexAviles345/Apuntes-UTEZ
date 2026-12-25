import java.util.Arrays;

public class App {
    public static void main(String[] args) throws Exception {
        Operaciones op = new Operaciones();
        int[] array = {3,7,1,12,5,8,5,2,8,22};

        System.out.println("Arreglo original:");
        System.out.println(Arrays.toString(array));

        System.out.println("Arreglo ordenado con Insertion Sort:");
        System.out.println(Arrays.toString(op.insertionSort(array)));
    }
}