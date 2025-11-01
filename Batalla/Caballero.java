package Batalla;

public class Caballero extends Soldado {
    private String arma;
    private boolean montando;
    public Caballero(String nombre, int vida, int fila, int columna) {
        super(nombre, vida, fila, columna);
        this.arma = "espada";
        this.montando = false;
    }
    public void alternarArma() {
        arma = arma.equals("espada") ? "lanza" : "espada";
        System.out.println(nombre + " cambia su arma a " + arma + ".");
    }
    public void montar() {
        if (!montando) {
            montando = true;
            arma = "lanza";
            System.out.println(nombre + " monta su caballo, arma: lanza, y se prepara para envestir.");
        }
    }
    public void desmontar() {
        if (montando) {
            montando = false;
            arma = "espada";
            System.out.println(nombre + " desmonta, defiende y cambia a espada.");
        }
    }
    public void envestir() {
        int ataques = montando ? 3 : 2;
        System.out.println(nombre + " envestir (" + ataques + " ataques).");
    }
    public void mostrarDatos() {
        System.out.println(nombre + " [Caballero, Vida: " + vida + ", Arma: " + arma +
                ", Montando: " + montando + ", Pos(" + fila + "," + columna + ")]");
    }
}