package JuegoDeSupervivencia;

import org.junit.Test;
import static org.junit.Assert.*;

public class MochilaTest {

    @Test
    public void casoA_GuardarTresObjetos() {

        Mochila mochila = new Mochila();

        mochila.guardar(new Comida(50,1));
        mochila.guardar(new Arma(10,1,1,1));
        mochila.guardar(new Arma(20,1,1,1));

        assertEquals(3, mochila.getCantidadObjetos());
    }

    @Test
    public void casoB_MochilaLlena() {

        Mochila mochila = new Mochila();

        mochila.guardar(new Comida(50,1));
        mochila.guardar(new Arma(10,1,1,1));
        mochila.guardar(new Arma(20,1,1,1));

        mochila.guardar(new Arma(30,1,1,1));

        assertEquals(3, mochila.getCantidadObjetos());
    }

    @Test
    public void casoC_AmpliarCapacidad() {

        Mochila mochila = new Mochila();

        mochila.guardar(new Comida(50,1));
        mochila.guardar(new Arma(10,1,1,1));
        mochila.guardar(new Arma(20,1,1,1));

        mochila.ampliarCapacidad(5);

        mochila.guardar(new Arma(30,1,1,1));
        mochila.guardar(new Arma(40,1,1,1));

        assertEquals(5, mochila.getCantidadObjetos());
    }
}
