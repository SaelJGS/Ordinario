package juego.modelo;

public abstract class Enemigo {
    private final String nombre;
    private final int vidaMaxima;
    private int vidaActual;
    private final int nivel;

    protected Enemigo(String nombre, int vidaMaxima, int nivel) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("nombre invalido");
        }
        if (vidaMaxima <= 0) {
            throw new IllegalArgumentException("la vida maxima debe ser mayor que 0");
        }
        if (nivel < 1) {
            throw new IllegalArgumentException("el nivel debe ser al menos 1");
        }
        this.nombre = nombre;
        this.vidaMaxima = vidaMaxima;
        this.vidaActual = vidaMaxima;
        this.nivel = nivel;
    }

    public void recibirDano(int dano) {
        if (dano < 0) {
            throw new IllegalArgumentException("el dano no puede ser negativo");
        }
        vidaActual = Math.max(0, vidaActual - dano);
    }

    public boolean estaVivo() {
        return vidaActual > 0;
    }

    public abstract int calcularAtaque();

    public String getNombre() {
        return nombre;
    }

    public int getVidaMaxima() {
        return vidaMaxima;
    }

    public int getVidaActual() {
        return vidaActual;
    }

    public int getNivel() {
        return nivel;
    }

    @Override
    public String toString() {
        return nombre + " (nivel " + nivel + ", vida " + vidaActual + "/" + vidaMaxima + ")";
    }
}
