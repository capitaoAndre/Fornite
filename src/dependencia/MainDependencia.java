package dependencia;

public class MainDependencia {
    public static void main(String[] args) {
        Jugador jugador = new Jugador("André");

        jugador.mostrarEstado();

        jugador.usarObjetoCurativo(new Vendas());
        jugador.usarObjetoCurativo(new MiniEscudo());
        jugador.usarObjetoCurativo(new Sorbete());
        jugador.usarObjetoCurativo(new Fogata());
    }
}