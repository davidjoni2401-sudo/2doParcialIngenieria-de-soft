package JuegoDeSupervivencia;

import java.util.Arrays;
import java.util.Collection;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import static org.junit.Assert.*;

@RunWith(value = Parameterized.class)
public class ParameterUserTest {

    private String valorActual;
    private Usuario usr;
    private int valorEsperado;

    public ParameterUserTest(String valorActual,
                             Usuario usr,
                             int valorEsperado) {

        this.valorActual = valorActual;
        this.usr = usr;
        this.valorEsperado = valorEsperado;
    }

    @Parameterized.Parameters
    public static Collection<Object[]> datos() {

        return Arrays.asList(new Object[][]{

            {"1234", new Usuario("Juanjo", 1212), 1234}, // ÉXITO
            {"123",  new Usuario("Juanjo", 1212), 1234}, // FALLA
            {"4321", new Usuario("Juanjo", 1212), 1234}  // FALLA

        });
    }

    @Test
    public void testCambioPass() {

        usr.cambioPassword(valorActual);

        assertEquals(valorEsperado, usr.getPass());
    }
}
