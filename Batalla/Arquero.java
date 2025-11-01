package Batalla;

public class Arquero extends Soldado {
    private int flechas;
    public Arquero(String nombre, int vida, int fila, int columna, int flechas) {
        super(nombre, vida, fila, columna);
        this.flechas = flechas;
    }
    public void disparar() {
        if (flechas > 0) {
            flechas--;
            System.out.println(nombre + " dispara una flecha. Quedan " + flechas + ".");
        } else {
            System.out.println(nombre + " no tiene flechas.");
        }
    }
    public void mostrarDatos() {
        System.out.println(nombre + " [Arquero, Vida: " + vida + ", Flechas: " + flechas +
                ", Pos(" + fila + "," + columna + ")]");
    }
}