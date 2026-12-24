public class Jerarquias {
    public static void main(String[] args) throws Exception {
        double resultado;
        
        resultado = 5 * 4 + 8 / 2 - 1;
        System.out.println("Operacion 1: " + resultado);

        resultado = 10 + 5 * 2 - 3 / 3;
        System.out.println("Operacion 2: " + resultado);

        resultado = (6 + 3) * 2 - 8 / 4;
        System.out.println("Operacion 3: " + resultado);

        resultado = (Math.pow(4, 2) + (4 * 5) / 2 - 3);
        System.out.println("Operacion 4: " + resultado);

        resultado = 8*(4-2*Math.sqrt(36)) + 7*Math.pow((3*2/2), 2);
        System.out.println("Operacion 5: " + resultado);
    }
}
