import java.util.Arrays;

public class Media implements Operacion {
    @Override
    public Object iniciar(int[] numeros) {
        double suma = 0;
        for (int num : numeros) {
            suma += num;
        }
        return suma / numeros.length;
    }
}
