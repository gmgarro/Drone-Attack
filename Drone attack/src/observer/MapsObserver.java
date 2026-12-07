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

        // Solo procesa mensajes de estado
        if (!mensaje.startsWith("STATE|")) {
            return;
        }

        String[] datos = mensaje.substring(6).split(";", -1);

        if (datos.length != 7) {
            return;
        }

        char[][] propio = convertirMapa(datos[5]);
        char[][] enemigo = convertirMapa(datos[6]);

        if (propio != null && enemigo != null
                && propio.length == enemigo.length) {

            mapaPropio.actualizarMapa(propio);
            mapaEnemigo.actualizarMapa(enemigo);
        }
    }

    // Convierte el texto recibido en una matriz
    private char[][] convertirMapa(String texto) {

        String[] filas = texto.split(",", -1);

        int tamano = filas.length;

        char[][] mapa = new char[tamano][tamano];

        for (int i = 0; i < tamano; i++) {

            if (filas[i].length() != tamano) {
                return null;
            }

            for (int j = 0; j < tamano; j++) {

                mapa[i][j] = filas[i].charAt(j);
            }
        }

        return mapa;
    }
}
