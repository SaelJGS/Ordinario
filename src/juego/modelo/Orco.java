package juego.modelo;

public class Orco extends Enemigo {
    private static final int ATAQUE_BASE = 5;

    public Orco(String nombre, int vidaMaxima, int nivel) {
        super(nombre, vidaMaxima, nivel);
    }

    @Override
    public int calcularAtaque() {
        return ATAQUE_BASE + 2 * getNivel();
    }

    @Override
    public String toString() {
        return "Orco " + super.toString();
    }
}
