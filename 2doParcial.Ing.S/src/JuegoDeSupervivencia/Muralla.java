package JuegoDeSupervivencia;

public class Muralla extends ObjetoInmovil {

    private int nivelRecuperacion;
    private int mejorasDefensa;

    public Muralla(int x, int y, int ancho, int alto,
                   String textura, int vida,
                   int resistenciaDisparos,
                   int nivelRecuperacion,
                   int mejorasDefensa) {

        super(x, y, ancho, alto, textura,
              vida, resistenciaDisparos);

        this.nivelRecuperacion = nivelRecuperacion;
        this.mejorasDefensa = mejorasDefensa;
    }
}
