public class Operaciones {

    // Esta funcion realiza la sucesion de fibonacci de forma recursiva
    public int fibonacciRecursivo( int n ){
        if ( n == 0 ) {
            // Caso base
            return 0;
        }
        else if(n == 1){
            // Caso base
            return 1;
        }
        else{
            // Caso recursivo
            return fibonacciRecursivo( n - 1 ) + fibonacciRecursivo( n - 2 );
        }
    }

    // Esta funcion realiza la sucesion de fibonacci con un ciclo for
    public int fibonacciIterativo( int n ){
        int n1 = 0, n2 = 1, r = 0; // Se le dan valores iniciales a los dos primeros numeros a sumar

        for ( int i = 2; i <= n; i++ ) {
            r = n1 + n2;
            n1 = n2; // Se toman los dos nuevos valores a sumar en la siguiente iteracion
            n2 = r;
        }
        
        return r;
    }
}
