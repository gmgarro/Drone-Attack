package model.drones;

import java.util.*;

class ExplosiveDrone extends Dron {
    public ExplosiveDrone(String id, int x, int y) { super(id, "explosive", 20, x, y); }
    @Override
    public List<int[]> calcularCeldasObjetivo(int tx, int ty, int mapSize) {
        List<int[]> celdas = new ArrayList<>();
        for (int dx = -1; dx <= 1; dx++) {
            for (int dy = -1; dy <= 1; dy++) {
                int nx = tx + dx, ny = ty + dy;
                if (nx >= 0 && nx < mapSize && ny >= 0 && ny < mapSize) {
                    celdas.add(new int[]{nx, ny});
                }
            }
        }
        return celdas;
    }
}