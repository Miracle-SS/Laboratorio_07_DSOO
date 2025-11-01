package Batalla;
import java.util.*;

public class Main {
    static Scanner sc = new Scanner(System.in);
    static Random rand = new Random();

    public static void main(String[] args) {
        while (true) {
            System.out.println("== Batalla por una jarra de chicha ==");
            System.out.println("1) Nueva batalla");
            System.out.println("2) Salir");
            System.out.print("Elige una opción: ");
            int op = sc.nextInt();
            sc.nextLine();
            if (op == 2) break;
            ejecutarBatalla();
        }
    }

    public static void ejecutarBatalla() {
        Ejercito ej1 = new Ejercito("Inglaterra");
        Ejercito ej2 = new Ejercito("Francia");
        generarEjercito(ej1, "1");
        generarEjercito(ej2, "2");
        System.out.println("\n--- COMIENZA LA BATALLA ---\n");
        boolean turnoEj1 = true;

        while (!ej1.estaDerrotado() && !ej2.estaDerrotado()) {
            Ejercito atacante = turnoEj1 ? ej1 : ej2;
            Ejercito defensor = turnoEj1 ? ej2 : ej1;
            System.out.println("\nTurno de " + atacante.getNombre());
            List<Soldado> vivos = atacante.getSoldadosVivos();
            if (vivos.isEmpty()) break;

            for (int i = 0; i < vivos.size(); i++) {
                System.out.println((i + 1) + ") " + vivos.get(i));
            }
            System.out.print("Elige un soldado: ");
            int idx = sc.nextInt() - 1;
            sc.nextLine();
            if (idx < 0 || idx >= vivos.size()) continue;
            Soldado elegido = vivos.get(idx);
            System.out.println("Acciones disponibles:");
            System.out.println("1) Atacar");
            System.out.println("2) Defender");
            System.out.print("Elige acción: ");
            int accion = sc.nextInt();
            sc.nextLine();

            switch (accion) {
                case 1 -> {
                    List<Soldado> enemigos = defensor.getSoldadosVivos();
                    if (enemigos.isEmpty()) break;
                    for (int i = 0; i < enemigos.size(); i++) {
                        System.out.println((i + 1) + ") " + enemigos.get(i));
                    }
                    System.out.print("Elige enemigo a atacar: ");
                    int idy = sc.nextInt() - 1;
                    sc.nextLine();
                    if (idy >= 0 && idy < enemigos.size()) {
                        Soldado enemigo = enemigos.get(idy);
                        int daño = Math.max(1, elegido.getAtaque() - enemigo.getDefensa());
                        enemigo.setPuntosVida(enemigo.getPuntosVida() - daño);
                        System.out.println(elegido.getNombre() + " ataca a " + enemigo.getNombre() +
                                " e inflige " + daño + " de daño.");
                        if (enemigo.getPuntosVida() <= 0)
                            System.out.println(enemigo.getNombre() + " ha caído en combate!");
                    }
                }
                case 2 -> {
                    elegido.defender();
                }
                default -> System.out.println("Acción inválida.");
            }

            turnoEj1 = !turnoEj1;
        }

        System.out.println("\n--- BATALLA FINALIZADA ---");
        if (ej1.estaDerrotado() && ej2.estaDerrotado())
            System.out.println("¡Empate! Ambos ejércitos fueron aniquilados.");
        else if (ej1.estaDerrotado())
            System.out.println("Gana " + ej2.getNombre());
        else
            System.out.println("Gana " + ej1.getNombre());
    }

    private static void generarEjercito(Ejercito ej, String sufijo) {
        int n = rand.nextInt(3, 6);
        for (int i = 0; i < n; i++) {
            int tipo = rand.nextInt(4);
            Soldado s;
            switch (tipo) {
                case 0 -> s = new Espadachin("Espadachin" + i + "X" + sufijo, rand.nextInt(3, 5), rand.nextInt(1, 4), rand.nextInt(3, 5), rand.nextDouble(1.0, 1.5));
                case 1 -> s = new Arquero("Arquero" + i + "X" + sufijo, rand.nextInt(1, 4), rand.nextInt(1, 3), rand.nextInt(1, 3), rand.nextInt(5, 10));
                case 2 -> s = new Caballero("Caballero" + i + "X" + sufijo, rand.nextInt(3, 6), rand.nextInt(2, 4), rand.nextInt(3, 5));
                default -> s = new Lancero("Lancero" + i + "X" + sufijo, rand.nextInt(1, 3), rand.nextInt(2, 4), rand.nextInt(1, 3));
            }
            ej.agregarSoldado(s);
        }
        System.out.println("Ejército " + ej.getNombre() + " generado con " + n + " soldados.");
    }
}