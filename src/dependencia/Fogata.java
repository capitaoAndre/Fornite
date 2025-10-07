package dependencia;

public class Fogata extends ObjetoCurativo {
    public Fogata() { super("Fogata"); }

    @Override
    public void aplicarEfecto(Jugador jugador) {
        jugador.setSalud(100);
        System.out.println(nombre + " encendida: cura completamente al jugador.");
        jugador.mostrarEstado();
    }
}