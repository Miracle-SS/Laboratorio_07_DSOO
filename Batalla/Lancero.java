package Batalla;

public class Lancero extends Soldado {
    private int longitudLanza;
    public Lancero(String nombre, int ataque, int defensa, int puntosVida) {
        super(nombre, ataque, defensa, puntosVida);
        this.longitudLanza = (int)(Math.random() * 3 + 2); // valor aleatorio simple
    }
    public void schiltrom() {
        System.out.println(nombre + " adopta formación Schiltrom, aumenta su defensa.");
        defensa += 1;
    }
    public String toString() {
        return super.toString() + " [Lanza: " + longitudLanza + "]";
    }
}