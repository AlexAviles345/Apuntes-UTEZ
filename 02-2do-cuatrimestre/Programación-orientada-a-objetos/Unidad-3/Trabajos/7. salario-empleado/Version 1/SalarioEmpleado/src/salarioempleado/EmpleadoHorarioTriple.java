/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package salarioempleado;

/**
 *
 *
 */
public class EmpleadoHorarioTriple extends Empleado {
       
    public EmpleadoHorarioTriple(double salario, int horasTrabajadas) { 
        super(salario, horasTrabajadas);
    } 
    
    @Override
    public double calcularSalario(){
        salarioFinal = salarioPorHora * ( horasArreglo[0] + (horasArreglo[1] * 2) + (horasArreglo[2] * 3));
        return salarioFinal;
    }
}
