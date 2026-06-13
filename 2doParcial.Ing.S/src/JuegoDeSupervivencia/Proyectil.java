package JuegoDeSupervivencia;

public class Proyectil {

    private String tipo;
    private int cantidad;
    private int danioCausado;
    private String efecto;

    public Proyectil(String tipo, int cantidad, int danioCausado, String efecto) {
        this.tipo = tipo;
        this.cantidad = cantidad;
        this.danioCausado = danioCausado;
        this.efecto = efecto;
    }

    public String getTipo() {
        return tipo;
    }

    public int getDanioCausado() {
        return danioCausado;
    }

    public String getEfecto() {
        return efecto;
    }

    public void usar() {
        if (cantidad > 0) {
            cantidad--;
            System.out.println("Proyectil usado: " + tipo);
            System.out.println("Efecto causado: " + efecto);
        } else {
            System.out.println("No quedan proyectiles de tipo " + tipo);
        }
    }
}
