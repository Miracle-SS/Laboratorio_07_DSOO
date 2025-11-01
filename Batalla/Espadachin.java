package Batalla;

public class Espadachin extends Soldado {
    private double longitudEspada;
    public Espadachin(String nombre, int ataque, int defensa, int puntosVida, double longitudEspada) {
        super(nombre, ataque, defensa, puntosVida);
        this.longitudEspada = longitudEspada;
    }
    public void crearMuroEscudos() {
        System.out.println(nombre + " forma un muro de escudos para defenderse.");
        defensa += 2;
    }
    public String toString() {
        return super.toString() + " [Espada: " + longitudEspada + "]";
    }
}