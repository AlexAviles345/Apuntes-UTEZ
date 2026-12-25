import java.util.Arrays;

public class App {
    public static void main(String[] args) throws Exception {
        int[] array = { 9, 7, 5, 11, 12, 2, 14, 3, 10, 6 };
        Operaciones op = new Operaciones();
        
        System.out.println("Arreglo original");
        System.out.println(Arrays.toString(array));
        
        int[] sortedArray = op.quickSort(array, 0, array.length - 1);
        
        System.out.println("Arreglo ordenado");
        System.out.println(Arrays.toString(sortedArray));
    }
}
