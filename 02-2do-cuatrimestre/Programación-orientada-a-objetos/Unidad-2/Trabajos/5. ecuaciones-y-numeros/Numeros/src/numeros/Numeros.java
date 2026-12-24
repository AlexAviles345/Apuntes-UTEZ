/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package numeros;

/**
 *
 *
 */
import java.util.Scanner;
public class Numeros {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // Definir variables
        Scanner leer = new Scanner(System.in);
        int numero = 0, sumaPares = 0, productoImpares = 1;
        double raiz3, raiz4;
        String mayorMenor3, mayorMenor4, cadena = "";
        
        // 2. Verificar que el numero sea positivo
        do{
            System.out.print("Ingrese un numero: ");
            numero = leer.nextInt();
            leer.nextLine();
            if(numero <= 0)
                System.out.println("Solo numeros positivos permitidos\n");
        }while(numero <= 0);
        
        // 3 y 4. Calcular suma de pares y producto de impares
        for(int i = 1; i <= numero; i++){
            if( i % 2 == 0 ){
                sumaPares += i;
            }
            else{
                productoImpares *= i;
            }
        }
        System.out.println("\nSuma de todos los pares: " + sumaPares);
        System.out.println("Producto de todos los impares: " + productoImpares);
        
        // 5. Calcular raices cuadradas y comparar 
        raiz3 = Math.sqrt(sumaPares);
        raiz4 = Math.sqrt(productoImpares);
        System.out.println("\nRaiz de " + sumaPares + " = " + raiz3);
        System.out.println("Raiz de " + productoImpares + " = " + raiz4);
        
        if( raiz3 > numero ){
            mayorMenor3 = "mayor";
        }
        else if( raiz3 < numero ){
            mayorMenor3 = "menor";
        }
        else{
            mayorMenor3 = "igual";
        }
        
        if( raiz4 > numero ){
            mayorMenor4 = "mayor";
        }
        else if( raiz4 < numero ){
            mayorMenor4 = "menor";
        }
        else{
            mayorMenor4 = "igual";
        }
        
        System.out.println("La raiz cuadrada de " + sumaPares + " (" + raiz3 + ")" + " es " + mayorMenor3 + " que " + numero);
        System.out.println("La raiz cuadrada de " + productoImpares + " (" + raiz4 + ")" + " es " + mayorMenor4 + " que " + numero);
        
        // 6. Crear String con todos los numeros
        for(int i = 1; i <= numero; i++){
            cadena += (i + " ");
        }
        System.out.println("\nString: " + cadena);
        
    }
    
}
