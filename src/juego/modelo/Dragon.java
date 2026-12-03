package juego.modelo;

public class Dragon extends Enemigo {
    private static final int ATAQUE_BASE = 15;

    public Dragon(String nombre, int vidaMaxima, int nivel) {
        super(nombre, vidaMaxima, nivel);
    }

    @Override
    public int calcularAtaque() {
        return ATAQUE_BASE + 4 * getNivel();
    }

    @Override
    public String toString() {
        return "Dragon " + super.toString();
    }
}
