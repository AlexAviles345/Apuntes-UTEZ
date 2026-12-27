public class StrategyTarjeta implements StrategyMetodoPago{

    @Override
    public boolean pagar(Double cantidad){
        System.out.println("Se ha pagado $" + cantidad + " con tarjeta de credito");
        return true;
    }

}
