package model.drones;

import java.util.*;

public abstract class Dron {
    protected final String id;
    protected final String tipo;
    protected final int costoEnergia;
    protected int x;
    protected int y;

    public Dron(String id, String tipo, int costoEnergia, int x, int y) {
        this.id = id;
        this.tipo = tipo;
        this.costoEnergia = costoEnergia;
        this.x = x;
        this.y = y;
    }

    public abstract List<int[]> calcularCeldasObjetivo(int targetX, int targetY, int mapSize);

    public String getId() { return id; }
    public String getTipo() { return tipo; }
    public int getCostoEnergia() { return costoEnergia; }
    public void mover(int nx, int ny) { this.x = nx; this.y = ny; }
}