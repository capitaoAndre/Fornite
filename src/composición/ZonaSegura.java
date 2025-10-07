package composición;

public class ZonaSegura {
        private String nombre;
        private double radio;
        private int dañoTormenta;
        private boolean activa;

        public ZonaSegura(String nombre, double radio, int dañoTormenta) {
            this.nombre = nombre;
            this.radio = radio;
            this.dañoTormenta = dañoTormenta;
            this.activa = true;
        }

        public void cerrarZona() {
            activa = false;
            System.out.println(nombre + " se ha cerrado.");
        }

        public void mostrarInfo() {
            System.out.println(nombre + " | Radio: " + radio + " | Daño: " + dañoTormenta + " | Activa: " + activa);
        }
    }


