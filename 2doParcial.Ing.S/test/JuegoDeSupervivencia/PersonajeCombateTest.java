package JuegoDeSupervivencia;

import org.junit.Test;
import static org.junit.Assert.*;

public class PersonajeCombateTest {

    @Test
    public void casoA_DanioSinMatar() {

        Heroe heroe = new Heroe(
                10,10,50,50,
                "Heroe.png",
                100,3,30,100);

        Enemigo enemigo = new Enemigo(
                20,20,40,40,
                "Hongo.png",
                50,1,10,80);

        heroe.atacar(enemigo);

        assertEquals(50, enemigo.getVida());
    }

    @Test
    public void casoB_DanioExacto() {

        Heroe heroe = new Heroe(
                10,10,50,50,
                "Heroe.png",
                100,3,54,100);

        Enemigo enemigo = new Enemigo(
                20,20,40,40,
                "Hongo.png",
                50,1,10,54);

        heroe.atacar(enemigo);

        assertEquals(0, enemigo.getVida());
    }

    @Test
    public void casoC_DanioMayorQueLaVida() {

        Heroe heroe = new Heroe(
                10,10,50,50,
                "Heroe.png",
                100,3,100,100);

        Enemigo enemigo = new Enemigo(
                20,20,40,40,
                "Hongo.png",
                50,1,10,40);

        heroe.atacar(enemigo);

        assertEquals(0, enemigo.getVida());
    }
}
