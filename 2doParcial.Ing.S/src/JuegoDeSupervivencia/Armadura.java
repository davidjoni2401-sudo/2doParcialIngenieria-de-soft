package JuegoDeSupervivencia;

import java.util.ArrayList;

public class Armadura {

    private int duracion;
    private int resistencia;
    private ArrayList<PiezaArmadura> piezas;

    public Armadura(int duracion, int resistencia) {
        this.duracion = duracion;
        this.resistencia = resistencia;
        piezas = new ArrayList<>();
    }

    public void equiparParte(PiezaArmadura pieza) {
        piezas.add(pieza);
        System.out.println("Pieza equipada: " + pieza.getTipo());
    }

    public void romper() {
        duracion = 0;
        piezas.clear();
        System.out.println("La armadura se rompió y se destruyeron sus partes");
    }

    public boolean estaActiva() {
        return duracion > 0;
    }
}
