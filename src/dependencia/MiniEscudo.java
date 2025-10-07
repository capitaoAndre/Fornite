package dependencia;


public class MiniEscudo extends ObjetoCurativo {
    public MiniEscudo() { super("Mini Escudo"); }

    @Override
    public void aplicarEfecto(Jugador jugador) {
        if (jugador.getEscudo() < 50) {
            jugador.setEscudo(jugador.getEscudo() + 25);
            System.out.println(nombre + " usado: proporciona 25 puntos de escudo (hasta 50).");
        } else {
            System.out.println("No se puede usar mini escudo con más de 50 puntos de escudo.");
        }
        jugador.mostrarEstado();
    }
}
