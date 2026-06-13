package JuegoDeSupervivencia;

public class Edificio extends ObjetoInmovil {

    public Edificio(int x, int y, int ancho, int alto,
                    String textura, int vida,
                    int resistenciaDisparos) {

        super(x, y, ancho, alto, textura,
              vida, resistenciaDisparos);
    }
}