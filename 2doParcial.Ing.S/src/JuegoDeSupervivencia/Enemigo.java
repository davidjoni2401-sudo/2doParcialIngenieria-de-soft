package JuegoDeSupervivencia;

public class Enemigo extends Personaje {

    public Enemigo(int x, int y, int ancho, int alto, String textura,
            int nivelEnergia, int numeroVidas,
            int capacidadOfensiva, int vida) {

        super(x, y, ancho, alto, textura,
                nivelEnergia, numeroVidas,
                capacidadOfensiva, vida);
    }

    public void recibirDanio(int danio) {

        vida -= danio;

        System.out.println("El enemigo recibió "
                + danio + " puntos de daño");

        if (vida > 0) {

            System.out.println("Vida restante: "
                    + vida);

        } else {

            vida = 0;

            System.out.println("Vida restante: "
                    + vida);

            morir();
        }
    }

    public void morir() {

        x = -1;
        y = -1;

        System.out.println("Enemigo eliminado");
        System.out.println("Nueva posicion: (" + x + "," + y + ")");
    }

    public int getVida() {
        return vida;
    }
}
