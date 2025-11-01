package Batalla;

public abstract class Soldado {
    protected String nombre;
    protected int ataque;
    protected int defensa;
    protected int puntosVida;
    public Soldado(String nombre, int ataque, int defensa, int puntosVida) {
        this.nombre = nombre;
        this.ataque = ataque;
        this.defensa = defensa;
        this.puntosVida = puntosVida;
    }
    public String getNombre() {
        return nombre;
    }
    public int getAtaque() {
        return ataque;
    }
    public int getDefensa() {
        return defensa;
    }
    public int getPuntosVida() {
        return puntosVida;
    }
    public void setPuntosVida(int puntosVida) {
        this.puntosVida = Math.max(0, puntosVida);
    }
    public void defender() {
        System.out.println(nombre + " se defiende, aumentando su defensa temporalmente.");
        defensa += 1;
    }
    public String toString() {
        return nombre + " [Vida: " + puntosVida + ", Atq: " + ataque + ", Def: " + defensa + "]";
    }
}