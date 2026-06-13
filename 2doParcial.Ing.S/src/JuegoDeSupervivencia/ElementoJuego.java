package JuegoDeSupervivencia;

public class ElementoJuego {

    protected int x;
    protected int y;
    protected int ancho;
    protected int alto;
    protected String textura;

    public ElementoJuego(int x, int y, int ancho, int alto, String textura) {
        this.x = x;
        this.y = y;
        this.ancho = ancho;
        this.alto = alto;
        this.textura = textura;
    }

    public void ubicar(int x, int y) {
        this.x = x;
        this.y = y;
    }
}
