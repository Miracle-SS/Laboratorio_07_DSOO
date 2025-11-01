package Batalla;

public class Mapa {
    private int filas = 8;
    private int columnas = 8;
    private String[][] tablero;
    public Mapa() {
        tablero = new String[filas][columnas];
        for (int i = 0; i < filas; i++)
            for (int j = 0; j < columnas; j++)
                tablero[i][j] = ".";
    }
    public boolean ocupado(int f, int c) {
        return !tablero[f][c].equals(".");
    }
    public void colocarSoldado(Soldado s, String simbolo) {
        tablero[s.getFila()][s.getColumna()] = simbolo;
    }
    public void mostrarMapa() {
        System.out.println("\n=== MAPA DE BATALLA ===");
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                System.out.print(tablero[i][j] + "\t");
            }
            System.out.println();
        }
        System.out.println();
    }
}