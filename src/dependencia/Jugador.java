package dependencia;

public class Jugador {

        private String nombre;
        private int salud;
        private int escudo;

        public Jugador(String nombre) {
            this.nombre = nombre;
            this.salud = 100;
            this.escudo = 0;
        }

        public void usarObjetoCurativo(ObjetoCurativo objeto) {
            objeto.aplicarEfecto(this);
        }

        public void mostrarEstado() {
            System.out.println(nombre + " → Salud: " + salud + " | Escudo: " + escudo + " | HP Total: " + getHP());
        }

        public int getSalud() { return salud; }
        public void setSalud(int salud) { this.salud = Math.min(salud, 100); }
        public int getEscudo() { return escudo; }
        public void setEscudo(int escudo) { this.escudo = Math.min(escudo, 100); }
        public int getHP() { return salud + escudo; }
    }
