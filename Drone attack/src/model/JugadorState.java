package model;

import model.drones.Dron;

import java.util.*;

public class JugadorState {
    public final int id;
    public final Tablero tablero;
    public int energia;
    public int impactosRealizados = 0;
    public boolean listoParaBatalla = false;
    public final Map<String, Dron> dronesActivos = new HashMap<>();

    public JugadorState(int id, int mapSize, int energiaInicial) {
        this.id = id;
        this.tablero = new Tablero(mapSize);
        this.energia = energiaInicial;
    }
}