import java.util.Arrays;

public class App {
    public static void main(String[] args) throws Exception {
        Operaciones op = new Operaciones();
        int[] array = {9,4,1,10,21,12,5,9,8,2,4};

        System.out.println("Arreglo original:");
        System.out.println(Arrays.toString(array));

        System.out.println("Arreglo ordenado con Selection Sort:");
        System.out.println(Arrays.toString(op.selectionSort(array)));
    }
}
