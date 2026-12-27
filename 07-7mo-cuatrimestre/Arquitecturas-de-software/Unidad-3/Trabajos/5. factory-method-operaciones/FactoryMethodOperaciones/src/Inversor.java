import java.util.Arrays;

public class Inversor implements Operacion {


    @Override
    public Object iniciar(int[] numeros){
        return new Object();
    }

    public int[] invertir(int[] numeros){
        int[] numerosInvertidos = new int[numeros.length];

        for(int i = 0; i < numeros.length; i++){
            numerosInvertidos[i] = numeros[numeros.length - i - 1];
        }

        return numerosInvertidos;
    }

}
