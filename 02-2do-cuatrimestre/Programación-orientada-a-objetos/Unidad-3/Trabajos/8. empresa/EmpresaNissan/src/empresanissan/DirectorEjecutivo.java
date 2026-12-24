/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package empresanissan;

/**
 *
 *
 */
public class DirectorEjecutivo extends Empleado {
    
    String puesto = "Director Ejecutivo";
    String[] opcionesDirector = {"Ver informacion de empleado", "Dar ascenso a empleado", "Despedir a empleado", "Renunciar", "Jubilarse", "Salir"};
    
    @Override
    public String[] consultarOpciones(){
        return opcionesDirector;
    }
    
    //Asciende un empleado a supervisor
    public void promocion(String nombre, String puesto){
        System.out.println("\nHas ascendido a " + nombre + " a " + puesto);
    }
    
    //Asciende un empleado a supervisor
    public void despedir(String nombre){
        System.out.println("\nHas despedido a " + nombre);
    }
    
}
