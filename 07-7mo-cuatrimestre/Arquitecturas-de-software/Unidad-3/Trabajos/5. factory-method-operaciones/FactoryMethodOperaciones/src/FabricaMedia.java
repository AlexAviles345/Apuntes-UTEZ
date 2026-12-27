public class FabricaMedia extends FabricaCalcular {
    @Override
    public Operacion iniciar() {
        return new Media();
    }
}
