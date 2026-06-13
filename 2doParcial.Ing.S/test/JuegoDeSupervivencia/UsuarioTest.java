/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package JuegoDeSupervivencia;

import java.time.LocalDate;
import org.junit.*;
import static org.junit.Assert.*;

public class UsuarioTest {

    private static Usuario usr;
    private static int i = 1;

    @BeforeClass
    public static void antesDeTodo() {

        usr = new Usuario("Juanjo", 1212);

        System.out.println("TEST de usuario");
    }

    @AfterClass
    public static void despuesDeTodo() {

        System.out.println("Fin de las pruebas "
                + LocalDate.now().minusDays(1));
    }

    @Before
    public void antes() {

        System.out.println("-------------------");
        System.out.println("Test N° " + i++);
    }

    @After
    public void despues() {

        System.out.println("-------------------");
    }

    @Test
    public void testValidarUsr() {

        int contra = 2222;

        assertTrue(usr.validarPassword(contra));
    }

    @Test
    public void testValidarEmail() {

        String email = "juan@gmail.com";

        assertTrue(
                email.contains("@")
                && email.contains(".")
                && email.length() < 20
        );
    }

    @Test
    public void testCambioPass() {

        String newPass = "1234";

        usr.cambioPassword(newPass);

        assertEquals(1234, usr.getPass());
    }

    @Test(timeout = 30)
    public void testDelay() {

        usr.delay(50);
    }

    @Test
    public void testUsuariosDiferentes() {

        Usuario u1 = new Usuario("Pedro", 1111);
        Usuario u2 = new Usuario("Maria", 2222);

        assertNotSame("mismo usuario", u1, u2);
    }
}
