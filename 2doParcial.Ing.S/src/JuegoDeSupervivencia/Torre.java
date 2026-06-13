package JuegoDeSupervivencia;

public class Torre extends ObjetoInmovil {

    private int alcance;
    private int potenciaDisparo;

    public Torre(int x, int y, int ancho, int alto,
                 String textura, int vida,
                 int resistenciaDisparos,
                 int alcance,
                 int potenciaDisparo) {

        super(x, y, ancho, alto, textura,
              vida, resistenciaDisparos);

        this.alcance = alcance;
        this.potenciaDisparo = potenciaDisparo;
    }
}
