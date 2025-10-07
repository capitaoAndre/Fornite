package dependencia;

public abstract class ObjetoCurativo {
    protected String nombre;

    public ObjetoCurativo(String nombre) {
        this.nombre = nombre;
    }

    public abstract void aplicarEfecto(Jugador jugador);
}