package JuegoDeSupervivencia;

public class Personaje extends ElementoJuego {

    protected int nivelEnergia;
    protected int numeroVidas;
    protected int capacidadOfensiva;
    protected int vida;

    public Personaje(int x, int y, int ancho, int alto, String textura,
            int nivelEnergia, int numeroVidas,
            int capacidadOfensiva, int vida) {

        super(x, y, ancho, alto, textura);

        this.nivelEnergia = nivelEnergia;
        this.numeroVidas = numeroVidas;
        this.capacidadOfensiva = capacidadOfensiva;
        this.vida = vida;
    }

    public void caminar() {
        System.out.println("Caminando...");
    }

    public void correr() {
        System.out.println("Corriendo...");
    }

    public void saltar() {
        System.out.println("Saltando...");
    }

    public void disparar() {
        System.out.println("Disparando...");
    }
}
