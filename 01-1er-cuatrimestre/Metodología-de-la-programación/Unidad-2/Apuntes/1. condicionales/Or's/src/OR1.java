public class OR1 {
    public static void main(String[] args) throws Exception {
        // operador OR ||
        // operador AND &&

        boolean regalo = true;
        boolean compra = true;
        boolean meGusto = true;
        boolean leGusto = true;
        if (regalo || compra) {
            System.out.println("Entramos a ver la pelicula");
            if (meGusto && leGusto){
                System.out.println("Les gusto la pelicula");
            } else {
                System.out.println("No les gusto");
            }
        } else {
            System.out.println("No entraron");
   
        }
    }
}
