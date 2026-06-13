package JuegoDeSupervivencia;

public class Heroe extends Personaje {

    private Mochila mochila;

    public Heroe(int x, int y, int ancho, int alto, String textura,
            int nivelEnergia, int numeroVidas,
            int capacidadOfensiva, int vida) {

        super(x, y, ancho, alto, textura,
                nivelEnergia, numeroVidas,
                capacidadOfensiva, vida);

        mochila = new Mochila();
    }

    public void atacar(Enemigo enemigo) {

        enemigo.recibirDanio(capacidadOfensiva);

        System.out.println("Heroe ataca con "
                + capacidadOfensiva + " puntos");
    }

    public Mochila getMochila() {
        return mochila;
    }

    public void curar(int puntos) {

        vida += puntos;

        if (vida > 100) {
            vida = 100;
        }

        System.out.println("Vida actual: "
                + vida);
    }

    public void recibirDanio(int danio) {

        vida -= danio;

        if (vida < 0) {
            vida = 0;
        }

        System.out.println("Vida luego del daño: " + vida);
    }
}
