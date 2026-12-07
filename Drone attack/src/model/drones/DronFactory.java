package model.drones;

import java.util.*;

public class DronFactory {
    private static int contador = 1;

    public static synchronized Dron crearDron(String tipo, int x, int y) {
        String id = "D" + (contador++);
        switch (tipo.toLowerCase()) {
            case "bomb":      return new BombDrone(id, x, y);
            case "explosive": return new ExplosiveDrone(id, x, y);
            case "sniper":    return new SniperDrone(id, x, y);
            case "multishot": return new MultiShotDrone(id, x, y);
            default: throw new IllegalArgumentException("Tipo de dron desconocido: " + tipo);
        }
    }
}