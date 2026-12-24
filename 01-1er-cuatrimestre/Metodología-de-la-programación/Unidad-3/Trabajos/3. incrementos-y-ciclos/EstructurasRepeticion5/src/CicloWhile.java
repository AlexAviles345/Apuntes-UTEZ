public class CicloWhile {
    public static void main(String[] args) throws Exception {
        int contador = 0, i = 1;
        // Se detiene el ciclo cuando el cuadrado del numero es igual a 100
        while((i*i) <= 100){
            if((i*i)%2 == 0){
                // Si es un cuadrado par, incrementa el contador
                contador++;
            }
            i++;
        }
        System.out.println("Numero de cuadrados pares del 1 al 100: " + contador);
    }
}
