public class TableroAjedrez extends Tablero {

    // CONSTRUCTORES
    public TableroAjedrez(String[] jugadores){
        super(jugadores);
    }

    // METODOS
    protected Juego crearJuego(){
        return new JuegoAjedrez("Alex", "Sam");
    }

}
