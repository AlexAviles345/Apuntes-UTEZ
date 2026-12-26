import java.util.*;

public class CalculadoraSingleton {
    private static CalculadoraSingleton unicaInstancia;

    private CalculadoraSingleton(){}

    public static CalculadoraSingleton getInstancie(){
        if(unicaInstancia == null){
            unicaInstancia = new CalculadoraSingleton();
        }
        return unicaInstancia;
    }

    // Método para calcular la Mediana
    public static double calcularMediana(int[] numeros) {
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

    // Método para calcular la Media
    public static double calcularMedia(int[] numeros) {
        double suma = 0;
        for (int num : numeros) {
            suma += num;
        }
        return suma / numeros.length;
    }

    // Método para calcular la Moda
    /*
    public static List<Integer> calcularModa(int[] numeros) {
        Map<Integer, Integer> frecuencia = new HashMap<>();

        // Contar las frecuencias de cada número
        for (int num : numeros) {
            frecuencia.put(num, frecuencia.getOrDefault(num, 0) + 1);
        }

        // Encontrar la frecuencia máxima
        int maxFrecuencia = Collections.max(frecuencia.values());

        // Crear una lista para almacenar los números que tienen la frecuencia máxima
        List<Integer> modas = new ArrayList<>();
        for (Map.Entry<Integer, Integer> entry : frecuencia.entrySet()) {
            if (entry.getValue() == maxFrecuencia) {
                modas.add(entry.getKey());
            }
        }

        return modas;
    }

     */

    // Método para calcular la Moda
    public static List<Integer> calcularModa(int[] numeros) {
        Map<Integer, Integer> frecuencia = new HashMap<>();
        int numero1 = 0;
        int numero0 = 0;

        // Contar las frecuencias de cada número
        for (int num : numeros) {
            if(num== 1){
                numero1 ++;
            }
            if(num== 0){
                numero0 ++;
            }
        }


        // Crear una lista para almacenar los números que tienen la frecuencia máxima
        List<Integer> modas = new ArrayList<>();
        modas.add(numero0);
        modas.add(numero1);

        return modas;
    }
}
