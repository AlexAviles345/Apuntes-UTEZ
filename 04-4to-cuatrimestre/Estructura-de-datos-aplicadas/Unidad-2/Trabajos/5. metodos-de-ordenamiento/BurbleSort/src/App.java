import java.util.Arrays;

public class App {
    public static void main(String[] args) throws Exception {
        Operaciones op = new Operaciones();
        int[] array = {7,2,1,4,9,8,10,12,3,6};

        System.out.println("Arreglo original:");
        System.out.println(Arrays.toString(array));

        System.out.println("Arreglo ordenado con Burble Sort:");
        System.out.println(Arrays.toString(op.burbleSort(array)));
    }
}
