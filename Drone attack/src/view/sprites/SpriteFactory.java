/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package view.sprites;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import javax.swing.ImageIcon;

public class SpriteFactory {

    private static final Color METAL = new Color(155, 165, 145);
    private static final Color SOMBRA = new Color(65, 80, 65);
    private static final Color LUZ = new Color(195, 205, 175);
    private static final Color ARENA = new Color(180, 150, 90);
    private static final Color NARANJA = new Color(220, 130, 65);

    // Crea el icono segun el tipo de elemento
    public static ImageIcon crearSprite(String tipo, int tamano) {

        BufferedImage imagen = new BufferedImage(
                32, 32, BufferedImage.TYPE_INT_ARGB);

        Graphics2D g = imagen.createGraphics();

        switch (tipo.toLowerCase()) {
            case "cuartel":
                dibujarCuartel(g);
                break;

            case "radar":
                dibujarRadar(g);
                break;

            case "torre":
                dibujarTorre(g);
                break;

            case "deposito":
                dibujarDeposito(g);
                break;

            case "bomb":
                dibujarBomb(g);
                break;

            case "explosive":
                dibujarExplosive(g);
                break;

            case "sniper":
                dibujarSniper(g);
                break;

            case "multishot":
                dibujarMultiShot(g);
                break;

            case "destruido":
                dibujarDestruido(g);
                break;
        }

        g.dispose();

        return new ImageIcon(imagen.getScaledInstance(
                tamano, tamano, java.awt.Image.SCALE_REPLICATE));
    }

    // Dibuja un edificio con techo y entrada
    private static void dibujarCuartel(Graphics2D g) {

        g.setColor(SOMBRA);
        g.fillRect(3, 26, 26, 4);

        g.setColor(METAL);
        g.fillRect(5, 12, 22, 15);

        g.setColor(LUZ);
        g.fillPolygon(
                new int[]{2, 16, 30},
                new int[]{13, 3, 13}, 3);

        g.setColor(SOMBRA);
        g.fillRect(13, 18, 6, 9);

        g.fillRect(7, 16, 4, 4);
        g.fillRect(21, 16, 4, 4);
    }

    // Dibuja la antena del radar
    private static void dibujarRadar(Graphics2D g) {

        g.setColor(SOMBRA);
        g.fillRect(6, 26, 20, 4);

        g.setColor(METAL);
        g.fillRect(14, 13, 4, 14);

        g.setColor(LUZ);
        g.fillArc(3, 0, 26, 22, 180, 180);

        g.setColor(METAL);
        g.drawLine(16, 15, 24, 4);

        g.setColor(NARANJA);
        g.fillRect(23, 3, 3, 3);
    }

    // Dibuja una torre de comunicacion
    private static void dibujarTorre(Graphics2D g) {

        g.setColor(SOMBRA);
        g.fillRect(5, 27, 22, 4);

        g.setColor(METAL);
        g.drawLine(7, 27, 16, 4);
        g.drawLine(25, 27, 16, 4);

        g.drawLine(10, 20, 22, 20);
        g.drawLine(12, 14, 20, 14);

        g.drawLine(10, 20, 20, 14);
        g.drawLine(22, 20, 12, 14);

        g.setColor(NARANJA);
        g.fillRect(14, 1, 4, 4);

        g.setColor(LUZ);
        g.drawLine(9, 3, 5, 1);
        g.drawLine(23, 3, 27, 1);
    }

    // Dibuja una caja de suministros
    private static void dibujarDeposito(Graphics2D g) {

        g.setColor(SOMBRA);
        g.fillRect(3, 26, 26, 4);

        g.setColor(ARENA);
        g.fillRect(4, 9, 24, 18);

        g.setColor(SOMBRA);
        g.drawLine(5, 10, 26, 25);
        g.drawLine(26, 10, 5, 25);

        g.setColor(LUZ);
        g.fillRect(3, 6, 26, 4);

        g.setColor(METAL);
        g.fillRect(13, 14, 6, 7);
    }

    // Dibuja un dron de cuatro helices
    private static void dibujarBomb(Graphics2D g) {

        g.setColor(METAL);
        g.drawLine(6, 6, 26, 26);
        g.drawLine(26, 6, 6, 26);

        dibujarHelice(g, 6, 6);
        dibujarHelice(g, 26, 6);
        dibujarHelice(g, 6, 26);
        dibujarHelice(g, 26, 26);

        g.setColor(METAL);
        g.fillRect(11, 8, 10, 16);

        g.setColor(SOMBRA);
        g.fillRect(13, 10, 6, 6);

        g.setColor(NARANJA);
        g.fillRect(14, 20, 4, 4);
    }

    // Dibuja una helice del dron
    private static void dibujarHelice(Graphics2D g, int x, int y) {

        g.setColor(SOMBRA);
        g.fillRect(x - 4, y - 4, 8, 8);

        g.setColor(LUZ);
        g.drawLine(x - 3, y, x + 3, y);
        g.drawLine(x, y - 3, x, y + 3);
    }

    // Dron pesado con carga explosiva
    private static void dibujarExplosive(Graphics2D g) {

        g.setColor(SOMBRA);
        g.fillRect(2, 9, 28, 14);

        g.setColor(METAL);
        g.fillRect(9, 3, 14, 26);

        g.setColor(LUZ);
        g.fillRect(12, 6, 8, 5);

        g.setColor(NARANJA);
        g.fillRect(12, 17, 8, 9);

        g.setColor(SOMBRA);
        g.drawLine(12, 17, 20, 25);
        g.drawLine(20, 17, 12, 25);

        dibujarHelice(g, 5, 16);
        dibujarHelice(g, 27, 16);
    }

    // Dron ligero con alas largas
    private static void dibujarSniper(Graphics2D g) {

        g.setColor(METAL);
        g.fillPolygon(
                new int[]{16, 20, 30, 20, 20, 24,
                          8, 12, 12, 2, 12},
                new int[]{1, 12, 23, 19, 27, 30,
                          30, 27, 19, 23, 12}, 11);

        g.setColor(SOMBRA);
        g.fillRect(14, 8, 4, 9);

        g.setColor(LUZ);
        g.fillRect(15, 2, 2, 5);
    }

    // Dron con varios lanzadores
    private static void dibujarMultiShot(Graphics2D g) {

        g.setColor(SOMBRA);
        g.fillRect(2, 9, 28, 15);

        g.setColor(METAL);
        g.fillRect(10, 5, 12, 23);

        g.setColor(LUZ);
        g.fillRect(13, 8, 6, 6);

        for (int x = 4; x <= 28; x += 8) {

            g.setColor(METAL);
            g.fillRect(x - 1, 3, 3, 14);

            g.setColor(NARANJA);
            g.fillRect(x - 1, 3, 3, 3);
        }
    }

    // Restos de una estructura destruida
    private static void dibujarDestruido(Graphics2D g) {

        g.setColor(new Color(65, 60, 55));
        g.fillOval(3, 3, 26, 26);

        g.setColor(SOMBRA);
        g.fillRect(6, 18, 8, 5);
        g.fillRect(18, 8, 6, 8);

        g.setColor(NARANJA);
        g.fillRect(14, 14, 4, 4);
        g.fillRect(21, 21, 3, 3);
    }
}
