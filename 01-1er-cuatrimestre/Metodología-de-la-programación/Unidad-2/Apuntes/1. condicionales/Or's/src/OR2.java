public class OR2 {
    public static void main(String[] args) throws Exception {
        // operador OR ||
        // operador AND &&
        int hora = 11;
        boolean bateria = true;
        boolean gasolina = true;
        boolean yoPlaya = false;
        boolean elOtroPlaya = true;
        if (hora < 12) {
            if (yoPlaya && elOtroPlaya) {
                System.out.println("si vamos a la playa");
            } else {
                System.out.println("vamos al bosque");
            }
            if (bateria && gasolina) {
                System.out.println("el coche funciona");

            } else {
                System.out.println("el coche no funciona");
            }

        }
    }
}
