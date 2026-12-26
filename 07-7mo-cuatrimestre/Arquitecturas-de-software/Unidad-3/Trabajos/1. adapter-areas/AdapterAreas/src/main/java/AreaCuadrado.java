public class AreaCuadrado implements ClienteCalculadora {

    private static final double PULGADAS_A_CM = 2.54;
    private final double ladoEnPulgadas;

    public AreaCuadrado(double ladoEnPulgadas) {
        this.ladoEnPulgadas = ladoEnPulgadas;
    }

    @Override
    public double calcular() {
        // Convertir de pulgadas a centímetros
        double ladoEnCm = ladoEnPulgadas * PULGADAS_A_CM;

        // Calcular el área usando centímetros
        return ladoEnCm * ladoEnCm;
    }

    public double getLadoEnPulgadas() {
        return ladoEnPulgadas;
    }
}

