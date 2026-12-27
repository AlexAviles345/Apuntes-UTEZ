public class AreaTriangulo implements ClienteCalculadora {

    private static final double PULGADAS_A_CM = 2.54;
    private final double baseEnPulgadas;
    private final double alturaEnPulgadas;

    public AreaTriangulo(double baseEnPulgadas, double alturaEnPulgadas) {
        this.baseEnPulgadas = baseEnPulgadas;
        this.alturaEnPulgadas = alturaEnPulgadas;
    }

    @Override
    public double calcular() {
        // Convertir de pulgadas a centímetros
        double baseEnCm = baseEnPulgadas * PULGADAS_A_CM;
        double alturaEnCm = alturaEnPulgadas * PULGADAS_A_CM;

        // Calcular el área usando centímetros
        return baseEnCm * alturaEnCm / 2;
    }

    public double getBaseEnPulgadas() {
        return baseEnPulgadas;
    }

    public double getAlturaEnPulgadas() {
        return alturaEnPulgadas;
    }
}
