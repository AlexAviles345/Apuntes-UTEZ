import org.junit.After;
import org.junit.Test;

import static org.junit.Assert.*;

public class InicioSesionTest {

    @Test
    public void iniciarSesion() {
        InicioSesion instancia = new InicioSesion();
        System.out.println("TC001: Prueba numero 1 del metodo de inicio de sesion");
        String correo = "persona@example.com";
        String contraseña = "contraseña123";
        boolean R_Esperado = true;
        boolean R_Obtenido = instancia.iniciarSesion(correo,contraseña);
        assertEquals(R_Esperado,R_Obtenido);
    }

    @Test
    public void iniciarSesion2() {
        InicioSesion instancia = new InicioSesion();
        System.out.println("TC002: Prueba numero 2 del metodo de inicio de sesion");
        String correo = "persona@example.com";
        String contraseña = "s53456";
        boolean R_Esperado = false;
        boolean R_Obtenido = instancia.iniciarSesion(correo,contraseña);
        assertEquals(R_Esperado,R_Obtenido);
    }

    @Test
    public void iniciarSesion3() {
        InicioSesion instancia = new InicioSesion();
        System.out.println("TC003: Prueba numero 3 del metodo de inicio de sesion");
        String correo = "otra.persona@example.com";
        String contraseña = "contraseña123";
        boolean R_Esperado = false;
        boolean R_Obtenido = instancia.iniciarSesion(correo,contraseña);
        assertEquals(R_Esperado,R_Obtenido);
    }

    @Test
    public void iniciarSesion4() {
        InicioSesion instancia = new InicioSesion();
        System.out.println("TC004: Prueba numero 4 del metodo de inicio de sesion");
        String correo = "persona@example.org";
        String contraseña = "contraseña123";
        boolean R_Esperado = false;
        boolean R_Obtenido = instancia.iniciarSesion(correo,contraseña);
        assertEquals(R_Esperado,R_Obtenido);
    }

    @Test
    public void iniciarSesion5() {
        InicioSesion instancia = new InicioSesion();
        System.out.println("TC005: Prueba numero 5 del metodo de inicio de sesion");
        String correo = "";
        String contraseña = "";
        boolean R_Esperado = false;
        boolean R_Obtenido = instancia.iniciarSesion(correo,contraseña);
        assertEquals(R_Esperado,R_Obtenido);
    }

}