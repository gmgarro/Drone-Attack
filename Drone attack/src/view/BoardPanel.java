/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package view;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import view.sprites.SpriteFactory;

public class BoardPanel extends JPanel {

    private final JPanel cuadricula;
    private JLabel[][] celdas;

    private int tamano;
    private final boolean enemigo;

    public BoardPanel(String titulo, int tamano, boolean enemigo) {

        this.enemigo = enemigo;

        setLayout(new BorderLayout(5, 5));
        setBackground(GameTheme.PANEL);

        setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(GameTheme.BORDE),
                BorderFactory.createEmptyBorder(10, 10, 10, 10)));

        JLabel encabezado = new JLabel(titulo);

        encabezado.setFont(GameTheme.SUBTITULO);
        encabezado.setForeground(enemigo
                ? GameTheme.ENEMIGO : GameTheme.VERDE);

        add(encabezado, BorderLayout.NORTH);

        cuadricula = new JPanel();
        cuadricula.setBackground(GameTheme.FONDO);

        add(cuadricula, BorderLayout.CENTER);

        crearTablero(tamano);
    }

    // Crea las celdas y sus coordenadas
    public void crearTablero(int tamano) {

        this.tamano = tamano;

        cuadricula.removeAll();

        cuadricula.setLayout(
                new GridLayout(tamano + 1, tamano + 1, 2, 2));

        celdas = new JLabel[tamano][tamano];

        cuadricula.add(crearCoordenada(""));

        for (int i = 0; i < tamano; i++) {
            cuadricula.add(crearCoordenada(String.valueOf(i)));
        }

        for (int fila = 0; fila < tamano; fila++) {

            cuadricula.add(crearCoordenada(String.valueOf(fila)));

            for (int columna = 0; columna < tamano; columna++) {

                JLabel celda = new JLabel("", SwingConstants.CENTER);

                celda.setOpaque(true);
                celda.setFont(GameTheme.NORMAL);
                celda.setForeground(GameTheme.SECUNDARIO);

                celda.setPreferredSize(new Dimension(32, 32));

                celdas[fila][columna] = celda;

                cuadricula.add(celda);

                actualizarCelda(fila, columna, enemigo ? '?' : '.');
            }
        }

        revalidate();
        repaint();
    }

    // Crea los numeros que identifican filas y columnas
    private JLabel crearCoordenada(String texto) {

        JLabel etiqueta = new JLabel(texto, SwingConstants.CENTER);

        etiqueta.setFont(GameTheme.NORMAL);
        etiqueta.setForeground(GameTheme.SECUNDARIO);

        return etiqueta;
    }

    // Actualiza el contenido visual de una celda
    public void actualizarCelda(int fila, int columna, char simbolo) {

        if (fila < 0 || fila >= tamano
                || columna < 0 || columna >= tamano) {
            return;
        }

        JLabel celda = celdas[fila][columna];

        celda.setIcon(null);
        celda.setText("");

        celda.setBackground((fila + columna) % 2 == 0
                ? GameTheme.TERRENO : GameTheme.TERRENO_ALT);

        switch (simbolo) {

            case 'C':
                celda.setIcon(SpriteFactory.crearSprite("cuartel", 24));
                break;

            case 'R':
                celda.setIcon(SpriteFactory.crearSprite("radar", 24));
                break;

            case 'T':
                celda.setIcon(SpriteFactory.crearSprite("torre", 24));
                break;

            case 'D':
                celda.setIcon(SpriteFactory.crearSprite("deposito", 24));
                break;

            case 'X':
                celda.setIcon(SpriteFactory.crearSprite("destruido", 24));
                celda.setBackground(GameTheme.FONDO);
                break;

            case '?':
                celda.setBackground(GameTheme.NIEBLA);
                celda.setText("?");
                break;

            case 'o':
                celda.setText("o");
                break;

            case '.':
                break;

            default:
                celda.setText(String.valueOf(simbolo));
                break;
        }
    }

    // Actualiza todas las celdas del mapa
    public void actualizarMapa(char[][] mapa) {

        if (mapa.length != tamano) {
            crearTablero(mapa.length);
        }

        for (int fila = 0; fila < tamano; fila++) {

            for (int columna = 0; columna < tamano; columna++) {

                actualizarCelda(fila, columna, mapa[fila][columna]);
            }
        }

        repaint();
    }
}
