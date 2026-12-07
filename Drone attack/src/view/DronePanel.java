/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package view;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import view.sprites.SpriteFactory;

public class DronePanel extends JPanel {

    public DronePanel() {

        setLayout(new GridLayout(4, 1, 5, 5));
        setBackground(GameTheme.FONDO);

        setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(GameTheme.BORDE),
                "ARSENAL",
                0, 0,
                GameTheme.SUBTITULO,
                GameTheme.VERDE));

        add(crearTarjeta("bomb", "BOMB", 10, "Impacto individual"));
        add(crearTarjeta("explosive", "EXPLOSIVE", 20, "Area 3x3"));
        add(crearTarjeta("sniper", "SNIPER", 15, "Largo alcance"));
        add(crearTarjeta("multishot", "MULTISHOT", 25, "Tres impactos"));
    }

    // Crea la tarjeta informativa de cada dron
    private JPanel crearTarjeta(String tipo, String nombre,
                                int energia, String descripcion) {

        JPanel tarjeta = new JPanel(new BorderLayout(8, 5));

        tarjeta.setBackground(GameTheme.PANEL);

        tarjeta.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(GameTheme.BORDE),
                BorderFactory.createEmptyBorder(8, 8, 8, 8)));

        JLabel imagen = new JLabel(
                SpriteFactory.crearSprite(tipo, 48));

        JLabel titulo = new JLabel(nombre);
        titulo.setFont(GameTheme.SUBTITULO);
        titulo.setForeground(GameTheme.VERDE);

        JLabel costo = new JLabel(energia + " EN");
        costo.setFont(GameTheme.NORMAL);
        costo.setForeground(GameTheme.ENEMIGO);

        JLabel detalle = new JLabel(descripcion);
        detalle.setFont(GameTheme.NORMAL);
        detalle.setForeground(GameTheme.SECUNDARIO);

        JPanel informacion = new JPanel(new GridLayout(3, 1));

        informacion.setOpaque(false);

        informacion.add(titulo);
        informacion.add(costo);
        informacion.add(detalle);

        tarjeta.add(imagen, BorderLayout.WEST);
        tarjeta.add(informacion, BorderLayout.CENTER);

        return tarjeta;
    }
}
