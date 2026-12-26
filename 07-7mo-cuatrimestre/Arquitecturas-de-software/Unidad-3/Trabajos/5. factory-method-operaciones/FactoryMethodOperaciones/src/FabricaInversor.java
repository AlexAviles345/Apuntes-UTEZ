public class FabricaInversor extends FabricaCalcular{

    @Override
    public Operacion iniciar() {
        return new Inversor();
    }


}
