package model.drones;

import java.util.*;

class MultiShotDrone extends Dron {
    private final Random rand = new Random();
    public MultiShotDrone(String id, int x, int y) { super(id, "multishot", 25, x, y); }
    @Override
    public List<int[]> calcularCeldasObjetivo(int tx, int ty, int mapSize) {
        List<int[]> celdas = new ArrayList<>();
        for (int i = 0; i < 3; i++) {
            celdas.add(new int[]{rand.nextInt(mapSize), rand.nextInt(mapSize)});
        }
        return celdas;
    }
}