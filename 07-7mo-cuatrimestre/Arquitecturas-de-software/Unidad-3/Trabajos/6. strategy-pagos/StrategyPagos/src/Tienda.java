//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Tienda {

    public static void main(String[] args) {

        // Se define la primera estrategia
        StrategyOxxo estrategiaOxxo = new StrategyOxxo();

        // Se define el contexto y se aplica la primer estrategia
        ContextoPago contextoPago = new ContextoPago(estrategiaOxxo);
        contextoPago.pagar(30.0);

        // Se cambia de estrategia y se aplica la segunda
        StrategyTarjeta estrategiaTrajeta = new StrategyTarjeta();
        contextoPago.cambiarMetodoPago(estrategiaTrajeta);
        contextoPago.pagar(200.0);

        // Se cambia de estrategia y se aplica la tercera
        StrategyTransferencia estrategiaTransferencia = new StrategyTransferencia();
        contextoPago.cambiarMetodoPago(estrategiaTransferencia);
        contextoPago.pagar(500.0);
    }
}