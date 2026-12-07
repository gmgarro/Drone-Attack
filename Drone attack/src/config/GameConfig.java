package config;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class GameConfig {

    // Instancia unica de la clase
    private static GameConfig instance;

    // Valores por defecto de la configuracion del juego
    private int mapSize = 10;          // Tamaño del mapa por defecto (10x10)
    private int maxDrones = 10;        // Cantidad maxima de drones
    private int turnTimeSeconds = 60;  // Tiempo limite por turno
    private int initialEnergy = 100;   // Energia inicial de cada dron
    private int scanCost = 10;         // Costo de energia al escanear
    private int moveCost = 5;          // Costo de energia al moverse

    // Constructor privado para evitar crear objetos desde otras clases
    private GameConfig() {
        cargarPropiedades();
    }

    // Retorna la unica instancia de la clase
    public static synchronized GameConfig getInstance() {
        if (instance == null) {
            instance = new GameConfig();
        }
        return instance;
    }

    // Carga los valores desde el archivo de configuracion
    private void cargarPropiedades() {
        Properties props = new Properties();

        try (FileInputStream fis = new FileInputStream("config.properties")) {
            props.load(fis);

            // Obtiene el tamaño del mapa y verifica que este entre 5 y 15
            int size = Integer.parseInt(props.getProperty("mapSize", "10"));
            this.mapSize = Math.max(5, Math.min(15, size));

            // Carga los demas valores del archivo
            this.maxDrones = Integer.parseInt(props.getProperty("maxDrones", "10"));
            this.turnTimeSeconds = Integer.parseInt(props.getProperty("turnTimeSeconds", "60"));
            this.initialEnergy = Integer.parseInt(props.getProperty("initialEnergy", "100"));
            this.scanCost = Integer.parseInt(props.getProperty("scanCost", "10"));
            this.moveCost = Integer.parseInt(props.getProperty("moveCost", "5"));

        } catch (IOException | NumberFormatException e) {
            // Si ocurre un error, se mantienen los valores por defecto
        }
    }

    // Permite cambiar el tamaño del mapa si esta dentro del rango permitido
    public void setMapSize(int size) {
        if (size >= 5 && size <= 15) {
            this.mapSize = size;
        }
    }

    // Metodos para obtener los valores de configuracion
    public int getMapSize() {
        return mapSize;
    }

    public int getMaxDrones() {
        return maxDrones;
    }

    public int getTurnTimeSeconds() {
        return turnTimeSeconds;
    }

    public int getInitialEnergy() {
        return initialEnergy;
    }

    public int getScanCost() {
        return scanCost;
    }

    public int getMoveCost() {
        return moveCost;
    }
}