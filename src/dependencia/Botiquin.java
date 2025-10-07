package dependencia;

public class Botiquin extends ObjetoCurativo {
    public Botiquin() { super("Botiquín"); }

    @Override
    public void aplicarEfecto(Jugador jugador) {
        jugador.setSalud(100);
        System.out.println(nombre + " usado: salud restaurada al 100%.");
        jugador.mostrarEstado();
    }
}

