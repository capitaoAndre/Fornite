package agregación;

class Arma {
    private String nombre;
    private String rareza;

    public Arma(String nombre, String rareza) {
        this.nombre = nombre;
        this.rareza = rareza;
    }

    public String getNombre() {
        return nombre;
    }

    public String getRareza() {
        return rareza;
    }

    public void mostrarInfo() {
        System.out.println(nombre + " (" + rareza + ")");
    }
}
