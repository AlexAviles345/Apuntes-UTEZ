import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner scan = new Scanner(System.in);

        System.out.print("Ingresa un numero: ");
        int numero = scan.nextInt();

        System.out.println("Factorial normal: " + factorialNormal(numero));
        System.out.println("Factorial recursivo: " + factorialRecursivo(numero));
    }

    public static int factorialRecursivo( int n ){
        if(n==0){
            return 1;
        }
        else{
            return n * factorialRecursivo( n - 1 );
        }
    }

    public static int factorialNormal( int n ){
        int factorial = 1;

        for(int i = 1; i <= n; i++){
            factorial *= i;
        }

        return factorial;
    }
}
