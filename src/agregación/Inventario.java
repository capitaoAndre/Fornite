package agregación;

class Inventario {
    private java.util.List<Arma> armas;
    private int capacidadMaxima;

    public Inventario(int capacidadMaxima) {
        this.capacidadMaxima = capacidadMaxima;
        armas = new java.util.ArrayList<>();
    }

    public boolean agregarArma(Arma arma) {
        if (armas.size() < capacidadMaxima) {
            armas.add(arma);
            System.out.println("Se añadió al inventario: " + arma.getNombre() + " (" + arma.getRareza() + ")");
            return true;
        } else {
            System.out.println("❌ Inventario lleno. No se puede añadir " + arma.getNombre() + ".");
            return false;
        }
    }

    public void mostrarArmas() {
        System.out.println("\nArmas en el inventario (" + armas.size() + "/" + capacidadMaxima + "):");
        for (Arma a : armas) {
            a.mostrarInfo();
        }
    }

    public void eliminarArma(String nombreArma) {
        armas.removeIf(a -> a.getNombre().equalsIgnoreCase(nombreArma));
        System.out.println("Se eliminó el arma: " + nombreArma);
    }
}
