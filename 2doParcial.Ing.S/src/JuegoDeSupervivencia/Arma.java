package JuegoDeSupervivencia;

import java.util.ArrayList;

public class Arma extends ObjetoMovil {

    private int potencia;
    private int cadenciaDisparo;
    private int velocidadDisparo;
    private int factorPotenciador;
    private int cantidadDisparos;
    private ArrayList<Proyectil> proyectiles;

    public Arma(int potencia, int cadenciaDisparo,
                int velocidadDisparo, int factorPotenciador) {

        super(0, 0, 0, 0, "");

        this.potencia = potencia;
        this.cadenciaDisparo = cadenciaDisparo;
        this.velocidadDisparo = velocidadDisparo;
        this.factorPotenciador = factorPotenciador;
        this.cantidadDisparos = 0;
        this.proyectiles = new ArrayList<>();
    }

    public void equiparProyectil(Proyectil p) {
        proyectiles.add(p);
        System.out.println("Proyectil equipado: " + p.getTipo());
    }

    public int calcularDanioTotal(int poderBaseHeroe) {
        return poderBaseHeroe + potencia + factorPotenciador;
    }

    public void disparar() {
        cantidadDisparos++;

        System.out.println("Disparo número: " + cantidadDisparos);

        if (cantidadDisparos >= 30) {
            destruir();
        }
    }

    public void destruir() {
        System.out.println("El arma se destruyó después de 30 disparos");
        System.out.println("Los proyectiles restantes pueden usarse en otra arma");
    }
}
