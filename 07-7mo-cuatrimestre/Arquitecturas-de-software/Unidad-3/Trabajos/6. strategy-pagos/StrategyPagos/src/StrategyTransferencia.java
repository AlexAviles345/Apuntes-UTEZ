public class StrategyTransferencia implements StrategyMetodoPago{
    @Override
    public boolean pagar(Double cantidad){
        System.out.println("Se ha pagado $" + cantidad + " por medio de transferencia bancaria");
        return true;
    }
}
