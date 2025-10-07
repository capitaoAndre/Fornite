package dependencia;

public class Vendas extends ObjetoCurativo {
    public Vendas() { super("Vendas"); }

    @Override
    public void aplicarEfecto(Jugador jugador) {
        if (jugador.getSalud() < 75) {
            jugador.setSalud(jugador.getSalud() + 15);
            System.out.println(nombre + " usadas: curan salud hasta máximo 75 puntos.");
        } else {
            System.out.println("No se pueden usar vendas con más del 75% de salud.");
        }
        jugador.mostrarEstado();
    }
}
