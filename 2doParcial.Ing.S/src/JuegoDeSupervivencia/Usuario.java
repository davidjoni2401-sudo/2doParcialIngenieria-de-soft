package JuegoDeSupervivencia;

public class Usuario {

    private String user;
    private int pass;

    public Usuario() {
    }

    public Usuario(String user, int pass) {
        this.user = user;
        this.pass = pass;
    }

    public boolean validarPassword(int contra) {
        return pass == contra;
    }

    public void cambioPassword(String newPass) {
        pass = Integer.parseInt(newPass);
        System.out.println("Nuevo Pass " + pass);
    }

    public void delay(int mili) {
        try {
            Thread.sleep(mili);
        } catch (InterruptedException ex) {
            System.out.println("Delay de " + mili + " milisegundos");
        }
    }

    public boolean usuariosDiferentes(Usuario u2) {
        return this != u2;
    }

    public int getPass() {
        return pass;
    }

    public String getUser() {
        return user;
    }
}
