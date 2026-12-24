/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package empresanissan;

/**
 *
 *
 */
import java.util.Scanner;

public class Gerente extends Empleado {
    
    String puesto = "Gerente";
    Scanner leer = new Scanner(System.in);
    String[] opcionesGerente = {"Ver informacion de empleados", "Ascender a empleado", "Dar de alta en SS", "Despedir empleado", "Renunciar", "Jubilarse", "Salir"};
    
    
    @Override
    public String[] consultarOpciones(){
        return opcionesGerente;
    }
    
    public String despedir(String nombre){
        System.out.println("\nSe ha despedido al empleado " + nombre);
        return "Inactivo";
    }
    
    //Asciende a un empleado a supervisor
    public void promocion(AyudanteGeneral ayudante){
        System.out.println("\nHas ascendido a " + ayudante.getNombre() + " a supervisor" );
    }
    
    public String darDeAltaSeguroSocial(String nombre){
        System.out.println("\nHas dado de alta a " + nombre );
        return "Activo";
    }

}
