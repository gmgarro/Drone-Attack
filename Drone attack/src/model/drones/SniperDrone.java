package model.drones;
import java.util.*;

class SniperDrone extends Dron {
    private final Random rand = new Random();
    public SniperDrone(String id, int x, int y) { super(id, "sniper", 15, x, y); }
    @Override
    public List<int[]> calcularCeldasObjetivo(int tx, int ty, int mapSize) {
        int fx = tx, fy = ty;
        // 80% de precisión; 20% se desvía a una celda adyacente
        if (rand.nextDouble() > 0.80) {
            int[] offsets = {-1, 0, 1};
            fx = Math.max(0, Math.min(mapSize - 1, tx + offsets[rand.nextInt(3)]));
            fy = Math.max(0, Math.min(mapSize - 1, ty + offsets[rand.nextInt(3)]));
        }
        return Collections.singletonList(new int[]{fx, fy});
    }
}