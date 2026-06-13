package JuegoDeSupervivencia;

import java.util.Arrays;
import java.util.Collection;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import static org.junit.Assert.*;

@RunWith(value = Parameterized.class)
public class ParameterMailTest {

    private String email;
    private boolean resultadoEsperado;

    public ParameterMailTest(String email,
            boolean resultadoEsperado) {

        this.email = email;
        this.resultadoEsperado = resultadoEsperado;
    }

    @Parameterized.Parameters
    public static Collection<Object[]> datos() {

        return Arrays.asList(new Object[][]{
            {"jorgesys@tototita.com", true},
            {"jorgesys@tototitacom", false},
            {"jorgesystototita.com", false},
            {"@jorgesystototita.com", false},
            {"jorgesystototita@com", false}

        });
    }

    public static boolean validarMail(String email) {

        return email.matches(
                "^[A-Za-z0-9._+-]+@[A-Za-z0-9-]+\\.[A-Za-z]{2,}$"
        );
    }

    @Test
    public void testValidarMail() {

        assertEquals(resultadoEsperado,
                validarMail(email));
    }
}
