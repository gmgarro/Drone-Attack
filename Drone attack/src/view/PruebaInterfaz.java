/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package view;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

public class PruebaInterfaz {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            JFrame ventana = new JFrame("Drone Attack");

            ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            ventana.setSize(1200, 550);
            ventana.setLocationRelativeTo(null);

            JPanel principal = new JPanel(new BorderLayout(10, 10));
            principal.setBackground(GameTheme.FONDO);

            JPanel mapas = new JPanel(new GridLayout(1, 2, 10, 10));
            mapas.setBackground(GameTheme.FONDO);

            BoardPanel propio = new BoardPanel("BASE ALIADA", 10, false);
            BoardPanel enemigo = new BoardPanel("SECTOR ENEMIGO", 10, true);

            // Estructuras de prueba
            propio.actualizarCelda(1, 1, 'C');
            propio.actualizarCelda(2, 3, 'R');
            propio.actualizarCelda(5, 5, 'T');
            propio.actualizarCelda(7, 7, 'D');

            enemigo.actualizarCelda(4, 4, 'X');
            enemigo.actualizarCelda(4, 5, 'o');
            enemigo.actualizarCelda(5, 4, 'o');

            mapas.add(propio);
            mapas.add(enemigo);

            principal.add(mapas, BorderLayout.CENTER);
            principal.add(new DronePanel(), BorderLayout.EAST);

            ventana.add(principal);
            ventana.setVisible(true);
        });
    }
}
