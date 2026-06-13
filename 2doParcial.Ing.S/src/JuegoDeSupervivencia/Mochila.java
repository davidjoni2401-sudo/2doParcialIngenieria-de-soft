package JuegoDeSupervivencia;

import java.util.ArrayList;

public class Mochila {

    private int capacidadMaxima;
    private ArrayList<ObjetoMovil> objetos;

    public Mochila() {

        capacidadMaxima = 3;
        objetos = new ArrayList<>();
    }

    public void guardar(ObjetoMovil obj) {

        if (objetos.size() < capacidadMaxima) {
            objetos.add(obj);
        }
    }

    public void ampliarCapacidad(int nuevaCapacidad) {
        capacidadMaxima = nuevaCapacidad;
    }

    public int getCantidadObjetos() {
        return objetos.size();
    }

    public int getCapacidadMaxima() {
        return capacidadMaxima;
    }
}
