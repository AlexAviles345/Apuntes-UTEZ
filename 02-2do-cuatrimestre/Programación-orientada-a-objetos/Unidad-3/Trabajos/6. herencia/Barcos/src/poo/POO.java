/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package poo;

/**
 *
 *
 */
public class POO {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Velero velero = new Velero();
        DeVapor vapor = new DeVapor();
        
        Barco[] bar = new Barco[2];
        
        bar[0] = velero;
        bar[1] = vapor;
        
        for(int i = 0; i < 2; i++){
            bar[i].alarma();
        }
        
        
    }
    
}
