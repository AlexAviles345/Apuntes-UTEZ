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

public class Supervisor extends Empleado {
    
    Scanner leer = new Scanner(System.in);
    
    String[] opcionesSupervisor = {"Ver informacion de empleado", "Asignar tarea a empleado", "Evaluar desempeño de empleado", "Renunciar", "Jubilarse", "Salir"};
    
    @Override
    public String[] consultarOpciones(){
        return opcionesSupervisor;
    }
    
    public boolean ascenderEmpleado(){
        return true;
    }
    
    public String despedir(String nombre, String puesto){
        System.out.println("Supervisor a despedido al " + puesto +" " + nombre);
        return "Inactivo";
    }
    
    //Define la nueva tarea a realizar por el empleado
    public String definirTareaAyudante(String nombre){
        String opcFinal = "";
        int opcNum;
        String opc1 = "Mantenimiento de la maquinaria", opc2 = "Asistencia en la linea de produccion", opc3 = "Manipulacion de materiales";
        
        System.out.println("\nSeleccione la nueva tarea para el empleado: ");
        System.out.println("1) " + opc1);
        System.out.println("2) " + opc2);
        System.out.println("3) " + opc3);
        System.out.print("Opcion: ");
        
        //Se designa la nueva tarea para el empleado
        opcNum = leer.nextInt(); 
        switch(opcNum){
            case 1:
                opcFinal = opc1;
                break;
            case 2:
                opcFinal = opc2;
                break;
            case 3:
                opcFinal = opc3;
                break;
        }
        
        System.out.println("\nSe le ha sido asignado " + opcFinal + " a " + nombre);
        
        return opcFinal;
    }
    
    // Evalua el desempeño del empleado
    public String evaluarDesempeñoAyudante(String nombre){
        int opcNum = 0;
        String opcFinal = "";
        String opc1 = "Bueno", opc2 = "Regular", opc3 = "Malo";
        String puesto = "Supervisor";
        
        do{
            System.out.println("\nIndique el desempeño del empleado: ");
            System.out.println("1) " + opc1);
            System.out.println("2) " + opc2);
            System.out.println("3) " + opc3);
            System.out.print("Opcion: ");
            opcNum = leer.nextInt();
                    
            if(opcNum<1 || opcNum>3){
                System.out.println("Opcion incorrecta");
            }
            
        }while(opcNum<1 || opcNum>3);
        
        switch(opcNum){
            case 1:
                opcFinal = opc1;
                break;
            case 2:
                opcFinal = opc2;
                break;
            case 3:
                opcFinal = opc3;
                break;
        }
        
        System.out.println("\nSe ha calificado como " + opcFinal + " el desempeño de " + nombre);
        
        if(opcFinal.equals("Bueno")){
            System.out.println("El salario de " + nombre + " ha aumentado $100");
        }
        else if(opcFinal.equals("Malo")){
            System.out.println("El salario de " + nombre + " ha disminuido $200");
        }
        
        return opcFinal;    
    }
}
