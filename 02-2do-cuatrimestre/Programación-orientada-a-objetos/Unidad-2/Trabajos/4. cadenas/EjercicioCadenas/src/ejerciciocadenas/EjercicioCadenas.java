/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejerciciocadenas;

/**
 *
 *
 */

import java.util.Scanner;

public class EjercicioCadenas {

    public static void main(String[] args) {
        // Definir variables
        Scanner leer = new Scanner(System.in);
        String frase = "", fraseInversa = "", fraseSinEspacios = "";
        int numVocales = 0;
        
        System.out.print("Ingrese una frase: ");
        frase = leer.nextLine();
        
        // Contar vocales
        String[] vocales = {"a", "e", "i", "o", "u"};
        for(int i = 0; i < frase.length(); i++){
            for(int j = 0; j < vocales.length; j++){
                if(frase.substring(i,i+1).equalsIgnoreCase(vocales[j])){
                    numVocales++;
                }
            }
        }
        
        // Imprimir en orden imverso
        for(int i = frase.length()-1; i >= 0; i--){
            fraseInversa += frase.charAt(i);
        }
        
        // Remplazar espacios en blanco
        for(int i = 0; i < frase.length(); i++){
            if(frase.substring(i,i+1).equals(" ")){
                fraseSinEspacios += "-";
            }
            else{
                fraseSinEspacios += frase.charAt(i);
            }
        }
        
        //Imprimir 
        System.out.println("\nNumero de vocales: " + numVocales);
        System.out.println("Frase inversa: " + fraseInversa);
        System.out.println("Frase sin espacios en blanco: " + fraseSinEspacios);
    }
}
