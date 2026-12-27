public class ContextoPago {
    StrategyMetodoPago estrategia;

    public ContextoPago(StrategyMetodoPago estrategia){
        this.estrategia = estrategia;
    }

    public Boolean cambiarMetodoPago(StrategyMetodoPago estrategia){
        this.estrategia = estrategia;
        return true;
    }

    public Boolean pagar(Double cantidad){
        return estrategia.pagar(cantidad);
    }
}
