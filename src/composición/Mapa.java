package composición;

public class Mapa {
    private int faseTormenta;
    private java.util.List<ZonaSegura> zonas;

    public Mapa() {
        this.faseTormenta = 1;
        this.zonas = new java.util.ArrayList<>();


        zonas.add(new ZonaSegura("Zona 1", 1500, 1));
        zonas.add(new ZonaSegura("Zona 2", 800, 2));
        zonas.add(new ZonaSegura("Zona 3", 400, 5));
    }

    public void avanzarFase() {
        if (faseTormenta < zonas.size()) {
            zonas.get(faseTormenta - 1).cerrarZona();
            faseTormenta++;
            System.out.println("fase de tormenta número " + faseTormenta);
        } else {
            System.out.println("estás en la última fase de la tormenta.");
        }
    }

    public void mostrarZonas() {
        System.out.println("\nFase actual de la tormenta: " + faseTormenta);
        for (ZonaSegura z : zonas) {
            z.mostrarInfo();
        }
    }
}
