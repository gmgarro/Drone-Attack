package model.drones;

import java.util.*;

class BombDrone extends Dron {
    public BombDrone(String id, int x, int y) { super(id, "bomb", 10, x, y); }
    @Override
    public List<int[]> calcularCeldasObjetivo(int tx, int ty, int mapSize) {
        return Collections.singletonList(new int[]{tx, ty});
    }
}