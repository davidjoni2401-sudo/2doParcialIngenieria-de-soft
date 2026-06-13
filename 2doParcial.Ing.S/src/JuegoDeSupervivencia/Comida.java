package JuegoDeSupervivencia;

public class Comida extends ObjetoMovil {

    private int cantidadVida;
    private int usos;

    public Comida(int cantidadVida, int usos) {

        super(0, 0, 0, 0, "");

        this.cantidadVida = cantidadVida;
        this.usos = usos;
    }

    public void curar(Heroe heroe) {

        if (usos > 0) {

            heroe.curar(cantidadVida);

            usos--;

            System.out.println("La comida fue consumida");
            System.out.println("Usos restantes: " + usos);

        } else {

            System.out.println("La comida ya no tiene usos");
        }
    }
}
