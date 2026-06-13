package JuegoDeSupervivencia;

public class Main {

    public static void main(String[] args) {

        Heroe heroe = new Heroe(
                10, 10,
                50, 50,
                "Heroe.png",
                100,
                3,
                60,
                100
        );

        Enemigo hongoSaltarin = new Enemigo(
                15, 15,
                40, 40,
                "Hongo.png",
                50,
                1,
                10,
                54 // vida
        );

        /*Enemigo enemigo = new Enemigo(
                20, 20,
                40, 40,
                "Hongo.png",
                50,
                1,
                20,
                54
        );*/
        //Comida manzana = new Comida(50, 1);
        //heroe.recibirDanio(32);       
        //manzana.curar(heroe);
        heroe.atacar(hongoSaltarin);

        Arma espada = new Arma(15, 2, 5, 10);

        Proyectil fuego = new Proyectil("Fuego", 5, 20, "Quema");
        Proyectil hielo = new Proyectil("Hielo", 3, 15, "Congela");
        Proyectil acido = new Proyectil("Acido", 4, 18, "Envenena");

        espada.equiparProyectil(fuego);
        espada.equiparProyectil(hielo);
        espada.equiparProyectil(acido);

        int danioTotal = espada.calcularDanioTotal(60);

        System.out.println("Daño total del héroe con arma: " + danioTotal);

        espada.disparar();
        fuego.usar();
    }
}
