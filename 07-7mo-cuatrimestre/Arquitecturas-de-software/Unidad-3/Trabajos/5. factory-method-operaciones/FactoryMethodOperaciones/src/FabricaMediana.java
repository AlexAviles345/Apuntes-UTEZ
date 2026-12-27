public class FabricaMediana extends FabricaCalcular {
    @Override
    public Operacion iniciar() {
        return new Mediana();
    }
}
