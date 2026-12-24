/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package salarioempleado;

/**
 *
 *
 */
public class EmpleadoHorarioNormal extends Empleado {

    public EmpleadoHorarioNormal(String nombre, double salario, int horasTrabajadas) { 
        super(nombre, salario, horasTrabajadas);
    }  
    
    @Override
    public double calcularSalario(){
        salarioFinal = salarioPorHora * horasArreglo[0];
        return salarioFinal;
    }
}
