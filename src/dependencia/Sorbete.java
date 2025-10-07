package dependencia;

public class Sorbete extends ObjetoCurativo {
    public Sorbete() { super("Sorbete"); }

    @Override
    public void aplicarEfecto(Jugador jugador) {
        int nuevaSalud = jugador.getSalud() + 25;
        int nuevoEscudo = jugador.getEscudo() + 25;
        jugador.setSalud(nuevaSalud);
        jugador.setEscudo(nuevoEscudo);
        System.out.println(nombre + " usado: +25 salud y +25 escudo.");
        jugador.mostrarEstado();
    }
}