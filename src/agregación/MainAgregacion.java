package agregación;

public class MainAgregacion {
    public static void main(String[] args) {

                Inventario inventario = new Inventario(5);

                Arma escopeta = new Arma("Escopeta de corredera", "Legendaria");
                Arma rifle = new Arma("Rifle de asalto", "Épica");
                Arma pistola = new Arma("Pistola", "Común");
                Arma fusil = new Arma("Fusil de tirador", "Rara");
                Arma subfusil = new Arma("Subfusil", "Poco común");
                Arma arco = new Arma("Arco explosivo", "Mítica");

                inventario.agregarArma(escopeta);
                inventario.agregarArma(rifle);
                inventario.agregarArma(pistola);
                inventario.agregarArma(fusil);
                inventario.agregarArma(subfusil);
                inventario.agregarArma(arco); // Este no entra (inventario lleno)

                inventario.mostrarArmas();

                inventario.eliminarArma("Pistola");
                inventario.mostrarArmas();
            }
        }

