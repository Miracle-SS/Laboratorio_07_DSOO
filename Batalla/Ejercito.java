package Batalla;
import java.util.*;

public class Ejercito {
    private String nombre;
    private List<Soldado> soldados;
    public Ejercito(String nombre) {
        this.nombre = nombre;
        this.soldados = new ArrayList<>();
    }
    public void agregarSoldado(Soldado s) {
        soldados.add(s);
    }
    public String getNombre() {
        return nombre;
    }
    public List<Soldado> getSoldados() {
        return soldados;
    }
    public List<Soldado> getSoldadosVivos() {
        List<Soldado> vivos = new ArrayList<>();
        for (Soldado s : soldados) {
            if (s.getPuntosVida() > 0) {
                vivos.add(s);
            }
        }
        return vivos;
    }
    public boolean estaDerrotado() {
        for (Soldado s : soldados) {
            if (s.getPuntosVida() > 0)
                return false;
        }
        return true;
    }
}