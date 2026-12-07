/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package observer;

import view.BoardPanel;

public class MapsObserver implements GameObserver {

    private final BoardPanel mapaPropio;
    private final BoardPanel mapaEnemigo;

    public MapsObserver(BoardPanel mapaPropio,
                        BoardPanel mapaEnemigo) {

        this.mapaPropio = mapaPropio;
        this.mapaEnemigo = mapaEnemigo;
    }

    @Override
    public void actualizar(String mensaje) {

        if (!mensaje.startsWith("STATE|")) {
            return;
        }

        String[] partes = mensaje.split("\\|", 4);

        if (partes.length != 4) {
            return;
        }

        // Obtiene los dos mapas enviados por el servidor
        char[][] propio = convertirMapa(partes[1]);
        char[][] enemigo = convertirMapa(partes[2]);

        if (propio != null && enemigo != null
                && propio.length == enemigo.length) {

            mapaPropio.actualizarMapa(propio);
            mapaEnemigo.actualizarMapa(enemigo);
        }
    }

    // Convierte el texto del servidor en una matriz
    private char[][] convertirMapa(String texto) {

        String[] filas = texto.split(";", -1);
        int tamano = filas.length;

        if (tamano < 5 || tamano > 15) {
            return null;
        }

        char[][] mapa = new char[tamano][tamano];

        for (int i = 0; i < tamano; i++) {

            String[] celdas = filas[i].split(",", -1);

            if (celdas.length != tamano) {
                return null;
            }

            for (int j = 0; j < tamano; j++) {

                if (celdas[j].length() != 1) {
                    return null;
                }

                mapa[i][j] = celdas[j].charAt(0);
            }
        }

        return mapa;
    }
}
