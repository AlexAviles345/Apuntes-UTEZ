public class TableroSolitario extends Tablero {

    // COSNTRUCTORES
    public TableroSolitario(String[] jugadores){
        super(jugadores);
    }

    // METODOS
    protected Juego crearJuego(){
        return new JuegoSolitario("Juan");
    }
}
