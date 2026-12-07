package model;

import java.util.*;

public class Tablero {

    // Atributos que representan el estado del tablero
    private final int size;
    private final TipoEstructura[][] estructuras;
    private final boolean[][] destruidas;
    private final boolean[][] reveladasPorEnemigo; // Casillas que puede ver el rival
    private final boolean[][] impactosRecibidos;

    // Inicializa el tablero y sus matrices
    public Tablero(int size) {
        this.size = size;
        this.estructuras = new TipoEstructura[size][size];
        this.destruidas = new boolean[size][size];
        this.reveladasPorEnemigo = new boolean[size][size];
        this.impactosRecibidos = new boolean[size][size];
    }

    // Verifica si una posicion esta dentro de los limites del tablero
    public boolean enRango(int x, int y) {
        return x >= 0 && x < size && y >= 0 && y < size;
    }

    // Verifica si una celda ya fue revelada o escaneada por el enemigo
    public boolean esCeldaRevelada(int x, int y) {
        return enRango(x, y) && reveladasPorEnemigo[x][y];
    }

    // Coloca una estructura si la posicion esta disponible
    public boolean colocarEstructura(TipoEstructura tipo, int x, int y) {
        if (!enRango(x, y) || estructuras[x][y] != null) return false;
        estructuras[x][y] = tipo;
        return true;
    }

    // Verifica si el tablero tiene al menos una estructura de cada tipo
    public boolean tieneTodasLasEstructurasMinimas() {
        Set<TipoEstructura> presentes = new HashSet<>();

        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (estructuras[i][j] != null) presentes.add(estructuras[i][j]);
            }
        }
        return presentes.size() == TipoEstructura.values().length;
    }

    // Verifica si existe una estructura del tipo indicado que no haya sido destruida
    public boolean tieneEstructuraActiva(TipoEstructura tipo) {
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (estructuras[i][j] == tipo && !destruidas[i][j]) return true;
            }
        }
        return false;
    }

    // Cuenta la cantidad de estructuras que siguen activas
    public int contarEstructurasActivas() {
        int count = 0;

        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (estructuras[i][j] != null && !destruidas[i][j]) count++;
            }
        }
        return count;
    }

    // Registra un impacto recibido y verifica si destruye una estructura
    public boolean recibirImpacto(int x, int y, boolean tieneDepositoActivo) {
        if (!enRango(x, y)) return false;

        boolean yaTeniaImpacto = impactosRecibidos[x][y];
        reveladasPorEnemigo[x][y] = true;
        impactosRecibidos[x][y] = true;

        if (estructuras[x][y] != null && !destruidas[x][y]) {

            // Si no tiene deposito activo, necesita dos impactos para destruir
            if (!tieneDepositoActivo && !yaTeniaImpacto) {
                return false;
            }

            destruidas[x][y] = true;
            return true;
        }
        return false;
    }

    // Escanea una zona de 3x3 y cuenta las estructuras que encuentra
    public int escanearZona(int cx, int cy) {
        int detectadas = 0;

        for (int dx = -1; dx <= 1; dx++) {
            for (int dy = -1; dy <= 1; dy++) {
                int nx = cx + dx, ny = cy + dy;

                if (enRango(nx, ny)) {
                    reveladasPorEnemigo[nx][ny] = true;

                    if (estructuras[nx][ny] != null && !destruidas[nx][ny]) {
                        detectadas++;
                    }
                }
            }
        }
        return detectadas;
    }

    // Cuenta las casillas que han sido reveladas al enemigo
    public int contarZonasReveladas() {
        int total = 0;

        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (reveladasPorEnemigo[i][j]) total++;
            }
        }
        return total;
    }

    // Convierte el tablero propio en texto para mostrarlo completo
    public String serializarMapaPropio() {
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {

                if (estructuras[i][j] != null) {
                    sb.append(destruidas[i][j] ? "X" : estructuras[i][j].getSimbolo());
                } else if (impactosRecibidos[i][j]) {
                    sb.append("o");
                } else {
                    sb.append(".");
                }

                if (j < size - 1) sb.append(",");
            }

            if (i < size - 1) sb.append(";");
        }
        return sb.toString();
    }

    // Convierte el tablero en texto aplicando la niebla de guerra
    public String serializarMapaParaEnemigo() {
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {

                if (!reveladasPorEnemigo[i][j]) {
                    sb.append("?");
                } else if (estructuras[i][j] != null) {
                    sb.append(destruidas[i][j] ? "X" : estructuras[i][j].getSimbolo());
                } else {
                    sb.append("o");
                }

                if (j < size - 1) sb.append(",");
            }

            if (i < size - 1) sb.append(";");
        }
        return sb.toString();
    }
}