import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class OperacionesTest {

    // Metodos de prueba de suma
    @Test
    public void sumaNumeros() {
        Operaciones instancia = new Operaciones();
        System.out.println("TC001_Suma: Prueba numero 1 de metodo suma");
        double a=5;
        double b=3;
        double R_Esperado=8;
        double R_Obtenido=instancia.sumaNumeros(a,b);
        assertEquals(R_Esperado,R_Obtenido, 2);
    }

    @Test
    public void sumaNumeros2() {
        Operaciones instancia = new Operaciones();
        System.out.println("TC002_Suma: Prueba numero 2 de metodo suma");
        double a=5;
        double b=-3;
        double R_Esperado=2;
        double R_Obtenido=instancia.sumaNumeros(a,b);
        assertEquals(R_Esperado,R_Obtenido, 2);
    }

    @Test
    public void sumaNumeros3() {
        Operaciones instancia = new Operaciones();
        System.out.println("TC003_Suma: Prueba numero 3 de metodo suma");
        double a=5;
        double b=0;
        double R_Esperado=5;
        double R_Obtenido=instancia.sumaNumeros(a,b);
        assertEquals(R_Esperado,R_Obtenido, 2);
    }

    // Metodos de prueba para resta
    @Test
    public void restaNumeros() {
        Operaciones instancia = new Operaciones();
        System.out.println("TC001_Resta: Prueba numero 1 de metodo resta");
        double a=4;
        double b=1;
        double R_Esperado=3;
        double R_Obtenido=instancia.restaNumeros(a,b);
        assertEquals(R_Esperado,R_Obtenido, 2);
    }

    @Test
    public void restaNumeros2() {
        Operaciones instancia = new Operaciones();
        System.out.println("TC002_Resta: Prueba numero 2 de metodo resta");
        double a=7;
        double b=-4;
        double R_Esperado=11;
        double R_Obtenido=instancia.restaNumeros(a,b);
        assertEquals(R_Esperado,R_Obtenido,2);
    }

    @Test
    public void restaNumeros3() {
        Operaciones instancia = new Operaciones();
        System.out.println("TC003_Resta: Prueba numero 3 de metodo resta");
        double a=1.25;
        double b=6.2;
        double R_Esperado=-4.95;
        double R_Obtenido=instancia.restaNumeros(a,b);
        assertEquals(R_Esperado,R_Obtenido, 2);
    }

    // Metodos de prueba para multiplicacion
    @Test
    public void multiplicacionNumeros() {
        Operaciones instancia = new Operaciones();
        System.out.println("TC001_Multiplicacion: Prueba numero 1 de metodo multiplicacion");
        double a=2;
        double b=3;
        double R_Esperado=6;
        double R_Obtenido=instancia.multiplicacionNumeros(a,b);
        assertEquals(R_Esperado,R_Obtenido, 2);
    }

    @Test
    public void multiplicacionNumeros2() {
        Operaciones instancia = new Operaciones();
        System.out.println("TC002_Multiplicacion: Prueba numero 2 de metodo multiplicacion");
        double a=-10;
        double b=3;
        double R_Esperado=-30;
        double R_Obtenido=instancia.multiplicacionNumeros(a,b);
        assertEquals(R_Esperado,R_Obtenido, 2);
    }

    @Test
    public void multiplicacionNumeros3() {
        Operaciones instancia = new Operaciones();
        System.out.println("TC003_Multiplicacion: Prueba numero 3 de metodo multiplicacion");
        double a=1.5;
        double b=8.9;
        double R_Esperado=13.35;
        double R_Obtenido=instancia.multiplicacionNumeros(a,b);
        assertEquals(R_Esperado,R_Obtenido, 2);
    }

    // Metodos de prueba para division
    @Test
    public void divisionNumeros() {
        Operaciones instancia = new Operaciones();
        System.out.println("TC001_Division: Prueba numero 1 de metodo division");
        double a=1;
        double b=2;
        double R_Esperado=0.5;
        double R_Obtenido=instancia.divisionNumeros(a,b);
        assertEquals(R_Esperado,R_Obtenido, 2);
    }

    @Test
    public void divisionNumeros2() {
        Operaciones instancia = new Operaciones();
        System.out.println("TC002_Division: Prueba numero 2 de metodo division");
        double a=-10;
        double b=5;
        double R_Esperado=-2;
        double R_Obtenido=instancia.divisionNumeros(a,b);
        assertEquals(R_Esperado,R_Obtenido, 2);
    }

    @Test
    public void divisionNumeros3() {
        Operaciones instancia = new Operaciones();
        System.out.println("TC003_Division: Prueba numero 3 de metodo division");
        double a=4.7;
        double b=-8.2;
        double R_Esperado=-0.57;
        double R_Obtenido=instancia.divisionNumeros(a,b);
        assertEquals(R_Esperado,R_Obtenido, 2);
    }

}