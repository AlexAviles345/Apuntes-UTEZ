/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package trabajofechas;

/**
 *
 *
 */
public class Fecha {
    
    int diaDefault, mesDefault, añoDefault;
    int dia, mes, año;
    String[] meses = {"enero", "febrero", "marzo", "abril", "mayo", "junio", "julio", "agosto", "septiembre", "octubre", "noviembre", "diciembre"};
    int[] numDiasMes = {31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
    
    public Fecha(int diaDefault, int mesDefault, int añoDefault){
        this.diaDefault = diaDefault;
        this.mesDefault = mesDefault;
        this.añoDefault = añoDefault;
        reiniciarFecha();
    }
    
    public void setFecha(int dia, int mes, int año){
        this.año = año;
        this.mes = mes;
        this.dia = dia;
        System.out.println("\n---------------------");
        System.out.println("La fecha ha cambiado al " + dia + " de " + meses[mes-1] + " de " + año);
        System.out.println("---------------------");
    }
    
    public void reiniciarFecha(){
        dia = diaDefault;
        mes = mesDefault;
        año = añoDefault;
        System.out.println("\n---------------------");
        System.out.println("La fecha se ha reiniciado al " + dia + " de " + meses[mes-1] + " de " + año);
        System.out.println("---------------------");
    }
    
    public void avanzarFecha(int dias, int meses, int años ){
        calcularDias(dias);
        calcularMeses(meses);
        año += años;
        System.out.println("\n---------------------");
        System.out.println("Has avanzado hasta el " + dia + " de " + this.meses[mes-1] + " de " +  año);
        System.out.println("---------------------");
    }
    
    public void visualizarFecha(){
        System.out.println("\n---------------------");
        System.out.println("Fecha actual: " + dia + " de " + meses[mes-1] + " de " + año);
        System.out.println("---------------------");
    }
    
    public boolean rangoCorrecto(int numero, int limiteInferior, int limiteSuperior, String tipoDato){
        boolean datosCorrectos = true;
        if( numero>= limiteInferior && numero <=limiteSuperior ){
            datosCorrectos = true;
        }else{
            datosCorrectos = false;
            System.out.println(tipoDato + " incorrectos");
        }
        return datosCorrectos;
    }
    
    public void calcularDias(int dias){
        boolean terminar = false;
        while(!terminar){
            if(dia+dias > numDiasMes[this.mes-1]){
                dia += dias;
                dia -= numDiasMes[this.mes-1];
                dias = dia;
                dia = 0;
                mes++;
                if(mes > 12 ){ 
                    año++;
                    mes = 1;
                    dia = 0;
                }
            }
            else{
                dia += dias;
                terminar = true;
            }
        }
    }
    
    public void calcularMeses(int meses){
        boolean terminar = false;
        while(!terminar){
            if(mes+meses > 12){
                mes += meses;
                mes -= 12;
                meses = mes;
                mes = 0;
                año++;  
            }
            else{
                mes += meses;
                terminar = true;
            }
        }
    }
    
    
}
