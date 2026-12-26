public class JuegoAjedrez implements Juego{

    // ATRIBUTOS
    private String jugadorUno;
    private String jugadorDos;

    //CONSTRUCTOR
    public JuegoAjedrez(String jugadorUno, String jugadorDos){
        this.jugadorUno = jugadorUno;
        this.jugadorDos = jugadorDos;
    }

    // METODOS
    @Override
    public void start() {}
}
