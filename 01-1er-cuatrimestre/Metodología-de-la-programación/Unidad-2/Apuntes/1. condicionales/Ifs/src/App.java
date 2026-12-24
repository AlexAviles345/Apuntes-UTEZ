public class App {
    public static void main(String[] args) throws Exception {
        // if simple
        int edad = 18;
        if (edad >= 18) {
            System.out.println("Mayor de edad");
        }
        // if-else
        int num = 3;
        if (num % 2 == 0) {
            System.out.println("es par");
        } else {
            System.out.println("no es par");
        }

        // else if
        int calificacion = 85;
        if (calificacion >= 90) {
            System.out.println("tienes A");
        } else if (calificacion >= 80) {
            System.out.println("tienes B");
        } else if (calificacion >= 70) {
            System.out.println("tienes C");
        } else {
            System.out.println("reprobaste");
        }

        //if-anidado
        int temperatura = 28;
        if (temperatura >= 30) {
            System.out.println("Hace Calor");
        } else {
            if (temperatura >= 25) {
                System.out.println("Esta agradable");
            } else {
                System.out.println("hace frio");
            }
        }
    }
}
