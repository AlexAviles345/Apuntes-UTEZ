import java.util.Arrays;

public class Mediana implements Operacion {
    @Override
    public Object iniciar(int[] numeros) {
        Arrays.sort(numeros);  // Ordenar el arreglo

        int n = numeros.length;
        if (n % 2 == 1) {
            // Si el número de elementos es impar, la mediana es el valor en el centro
            return numeros[n / 2];
        } else {
            // Si el número de elementos es par, la mediana es el promedio de los dos valores centrales
            return (numeros[n / 2 - 1] + numeros[n / 2]) / 2.0;
        }
    }
}
