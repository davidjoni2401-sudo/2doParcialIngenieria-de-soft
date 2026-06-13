package JuegoDeSupervivencia;

public class JefeFinal extends Enemigo {

    private int cantidadEvoluciones;
    private int potenciaSuperpoder;
    private boolean vuela;

    public JefeFinal(int x, int y, int ancho, int alto, String textura,
            int nivelEnergia, int numeroVidas,
            int capacidadOfensiva, int vida,
            int cantidadEvoluciones,
            int potenciaSuperpoder,
            boolean vuela) {

        super(x, y, ancho, alto, textura,
                nivelEnergia, numeroVidas,
                capacidadOfensiva, vida);

        this.cantidadEvoluciones = cantidadEvoluciones;
        this.potenciaSuperpoder = potenciaSuperpoder;
        this.vuela = vuela;
    }

    public void evolucionar() {
        cantidadEvoluciones++;
    }

    public void lanzarSuperpoder() {
        System.out.println("Superpoder activado");
    }

    public void volar() {
        if (vuela) {
            System.out.println("Volando...");
        }
    }
}
