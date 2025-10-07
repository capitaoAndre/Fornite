package asociación;

public class MainAsociacion {
    public static void main(String[] args) {
        Escuadron escuadron = new Escuadron();

        Jugador j1 = new Jugador("André");
        Jugador j2 = new Jugador("Alex");
        Jugador j3 = new Jugador("Mía");
        Jugador j4 = new Jugador("Luis");
        Jugador j5 = new Jugador("Sofía");

        j1.unirseEscuadron(escuadron);
        j2.unirseEscuadron(escuadron);
        j3.unirseEscuadron(escuadron);
        j4.unirseEscuadron(escuadron);
        j5.unirseEscuadron(escuadron);

        escuadron.mostrarJugadores();
    }
}

