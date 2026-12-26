import java.util.*;

public class Moda implements Operacion {
    @Override
    public Object iniciar(int[] numeros) {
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
}
