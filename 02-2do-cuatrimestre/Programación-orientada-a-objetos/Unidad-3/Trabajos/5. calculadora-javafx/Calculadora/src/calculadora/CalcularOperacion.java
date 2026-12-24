/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package calculadora;

/**
 *
 *
 */
public class CalcularOperacion {

    private double num1, num2;
    private String numeroCadena1 = "", numeroCadena2 = "", operacionCompleta = "", tipoOperacion = "";
    private boolean operacionActive = false, puntoDecimal = false;
    private double resultado = 0;

    public void crearCadenaOperacion(String caracter) {
        operacionCompleta += caracter;
    }

    public void crearNumero(String caracter) {
        if (operacionActive) {
            //Regresar todos los valores a 0
            reiniciarValores();
        }

        // Si es el numero 1 el que se va a armar
        int contadorNumeros = 1;
        if (tipoOperacion.equals("")) {
            numeroCadena1 += caracter;
        } else {
            numeroCadena2 += caracter;
//            if( puntoDecimal&& contadorNumeros == 1){
//                contadorNumeros++;
//                puntoDecimal = false;
//            }
        }

        if (caracter.equals(".")) {
            puntoDecimal = true;
        }
    }

    public void definirOperacion(String tipoOperacion) {
        this.tipoOperacion = tipoOperacion;
        puntoDecimal = false;
    }

    public void realizarOperacion() {
        // Se convierten las cadenas de numeros a numeros
        convertirANumeros();

        // Se calcula el resultado de la operacion
        if (tipoOperacion.equalsIgnoreCase("suma")) {
            resultado = num1 + num2;
        } else if (tipoOperacion.equalsIgnoreCase("resta")) {
            resultado = num1 - num2;
        } else if (tipoOperacion.equalsIgnoreCase("multiplicacion")) {
            resultado = num1 * num2;
        } else if (tipoOperacion.equalsIgnoreCase("division")) {
            resultado = num1 / num2;
        }

        // Define si va a mostrar al usuario el resultado con puntos decimales
        if (resultado > (int) (resultado) && resultado < resultado + 1) {
            operacionCompleta += resultado;
        } else {
            operacionCompleta += (int) (resultado);
        }

        operacionActive = true;
    }

    // Metodo para convertir a numeros las cadenas de los numeros
    public void convertirANumeros() {
        num1 = Double.parseDouble(numeroCadena1);
        num2 = Double.parseDouble(numeroCadena2);
    }

    public double devolverResultado() {
        return resultado;
    }

    public String devolverCadenaOperacion() {
        return operacionCompleta;
    }

    public boolean puntoDecimalActivado() {
        return puntoDecimal;
    }
    
    public void desabilitarPuntoDecimal( boolean estado ){
        puntoDecimal = estado;
    }
    
    public void reiniciarValores(){
        //Regresar todos los valores a 0
        numeroCadena1 = "";
        numeroCadena2 = "";
        tipoOperacion = "";
        operacionCompleta = "";
        tipoOperacion = "";
        operacionActive = false;
        puntoDecimal = false;
        resultado = 0;
    }
}
