package juego.modelo;

public class Arquero extends Personaje {
    private final int punteria;
    private int flechas;

    public Arquero(String nombre, int vidaMaxima, int nivel, int punteria, int flechas) {
        super(nombre, vidaMaxima, nivel);
        if (punteria < 0) {
            throw new IllegalArgumentException("la punteria no puede ser negativa");
        }
        if (flechas < 0) {
            throw new IllegalArgumentException("las flechas no pueden ser negativas");
        }
        this.punteria = punteria;
        this.flechas = flechas;
    }

    @Override
    public int calcularAtaque() {
        if (flechas == 0) {
            return 0;
        }
        flechas--;
        return punteria + getNivel();
    }

    public int getPunteria() {
        return punteria;
    }

    public int getFlechas() {
        return flechas;
    }

    @Override
    public String toString() {
        return "Arquero " + super.toString() + " punteria " + punteria + " flechas " + flechas;
    }
}
