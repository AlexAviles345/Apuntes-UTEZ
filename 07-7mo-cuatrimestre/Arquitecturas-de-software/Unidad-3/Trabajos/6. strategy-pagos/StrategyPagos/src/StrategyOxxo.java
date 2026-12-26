public class StrategyOxxo implements StrategyMetodoPago{

    @Override
    public boolean pagar(Double cantidad){
        System.out.println("Se ha pagado $" + cantidad + " a traves de Oxxo");
        System.out.println("Numero aleatorio 1: " + ((int) (Math.random() * 90) + 10));
        System.out.println("Numero aleatorio 2: " + ((int) (Math.random() * 90) + 10));
        return true;
    }

}
