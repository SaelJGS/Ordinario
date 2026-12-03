package juego.modelo;

public class Mago extends Personaje {
    private static final int COSTE_HECHIZO = 10;

    private final int poderMagico;
    private int mana;

    public Mago(String nombre, int vidaMaxima, int nivel, int poderMagico, int mana) {
        super(nombre, vidaMaxima, nivel);
        if (poderMagico < 0) {
            throw new IllegalArgumentException("el poder magico no puede ser negativo");
        }
        if (mana < 0) {
            throw new IllegalArgumentException("el mana no puede ser negativo");
        }
        this.poderMagico = poderMagico;
        this.mana = mana;
    }

    @Override
    public int calcularAtaque() {
        if (mana < COSTE_HECHIZO) {
            return 0;
        }
        mana -= COSTE_HECHIZO;
        return 2 * poderMagico + getNivel();
    }

    public int getPoderMagico() {
        return poderMagico;
    }

    public int getMana() {
        return mana;
    }

    @Override
    public String toString() {
        return "Mago " + super.toString() + " poder magico " + poderMagico + " mana " + mana;
    }
}
