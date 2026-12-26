public class FabricaModa extends FabricaCalcular {
    @Override
    public Operacion iniciar() {
        return new Moda();
    }
}
