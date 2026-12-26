public abstract class Tablero {

    // ATRIBUTOS
    private Juego juego;
    private String[] jugadores;

    // CONSTRUCTORES
    public Tablero(String[] jugadores){
        this.jugadores = jugadores;
    }

    // ATRIBUTOS
    protected Juego crearJuego(){
        return juego;
    }

    public String[] getJugadores(){
        return jugadores;
    }

    public void inicializar(){}
}
