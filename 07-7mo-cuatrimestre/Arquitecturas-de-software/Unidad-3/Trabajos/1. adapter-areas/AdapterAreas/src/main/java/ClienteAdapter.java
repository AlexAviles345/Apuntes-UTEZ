public class ClienteAdapter implements ClienteCalculadora {

    private final ClienteCalculadora calculadora;

    public ClienteAdapter(ClienteCalculadora calculadora) {
        this.calculadora = calculadora;
    }

    @Override
    public double calcular() {

        if (calculadora instanceof AreaTriangulo area) {
            // Crear nueva instancia con valores NEGATIVOS
            ClienteCalculadora adaptado =
                    new AreaTriangulo(
                            ((AreaTriangulo) calculadora).getBaseEnPulgadas() * -1,
                            ((AreaTriangulo) calculadora).getAlturaEnPulgadas() * -1
                    );

            // Resultado original
            double resultado = adaptado.calcular();

            // Adaptador: dividir entre 6
            return resultado / 6;
        }

        if (calculadora instanceof AreaCuadrado area) {
            // Crear nueva instancia con valores NEGATIVOS
            ClienteCalculadora adaptado =
                    new AreaCuadrado(
                            ((AreaCuadrado) calculadora).getLadoEnPulgadas() * -1
                    );

            // Resultado original
            double resultado = adaptado.calcular();

            // Adaptador: dividir entre 6
            return resultado / 6;
        }

        // Para cualquier otra implementación futura
        double resultado = calculadora.calcular();
        return resultado / 6;
    }

}
