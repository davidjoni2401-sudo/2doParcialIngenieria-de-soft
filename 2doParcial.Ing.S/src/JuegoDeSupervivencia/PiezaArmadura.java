package JuegoDeSupervivencia;

public class PiezaArmadura {

    private String tipo;
    private int resistencia;
    private int duracion;

    public PiezaArmadura(String tipo, int resistencia, int duracion) {
        this.tipo = tipo;
        this.resistencia = resistencia;
        this.duracion = duracion;
    }

    public String getTipo() {
        return tipo;
    }

    public boolean estaRota() {
        return duracion <= 0;
    }
}
