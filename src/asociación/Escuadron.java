package asociación;

class Escuadron {
    private java.util.List<Jugador> jugadores;

    public Escuadron() {
        this.jugadores = new java.util.ArrayList<>();
    }

    public boolean agregarJugador(Jugador jugador) {
        if (jugadores.size() < 4) {  // máximo 4 jugadores
            jugadores.add(jugador);
            return true;
        } else {
            return false;
        }
    }

    public void mostrarJugadores() {
        System.out.println("Escuadrón (" + jugadores.size() + "/4 jugadores):");
        for (Jugador j : jugadores) {
            System.out.println("- " + j.getNombre());
        }
    }
}