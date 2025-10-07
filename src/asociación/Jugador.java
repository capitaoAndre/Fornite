package asociación;

class Jugador {
    private String nombre;
    private Escuadron escuadron;

    public Jugador(String nombre) {
        this.nombre = nombre;
    }

    public void unirseEscuadron(Escuadron escuadron) {
        if (escuadron.agregarJugador(this)) {
            this.escuadron = escuadron;
            System.out.println(nombre + " se unió a un escuadrón.");
        } else {
            System.out.println("El escuadrón ya está lleno. " + nombre + " no puede unirse.");
        }
    }

    public void mostrarInfo() {
        if (escuadron != null)
            System.out.println(nombre + " forma parte de un escuadrón.");
        else
            System.out.println(nombre + " juega en modo solitario.");
    }

    public String getNombre() {
        return nombre;
    }
}

