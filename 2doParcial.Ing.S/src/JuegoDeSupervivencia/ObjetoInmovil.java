package JuegoDeSupervivencia;

public class ObjetoInmovil extends ElementoJuego {

    protected int vida;
    protected int resistenciaDisparos;

    public ObjetoInmovil(int x, int y, int ancho, int alto,
            String textura, int vida,
            int resistenciaDisparos) {

        super(x, y, ancho, alto, textura);

        this.vida = vida;
        this.resistenciaDisparos = resistenciaDisparos;
    }
}
