/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package observer;

import javax.swing.JLabel;

public class StatsObserver implements GameObserver {

    private final JLabel energia;
    private final JLabel turno;
    private final JLabel estructuras;
    private final JLabel impactos;
    private final JLabel descubiertas;

    public StatsObserver(JLabel energia, JLabel turno,
                         JLabel estructuras, JLabel impactos,
                         JLabel descubiertas) {

        this.energia = energia;
        this.turno = turno;
        this.estructuras = estructuras;
        this.impactos = impactos;
        this.descubiertas = descubiertas;
    }

    @Override
    public void actualizar(String mensaje) {

        if (!mensaje.startsWith("STATE|")) {
            return;
        }

        // Separa los mapas de las estadisticas
        String[] partes = mensaje.split("\\|", 4);

        if (partes.length != 4) {
            return;
        }

        // Obtiene los valores de las estadisticas
        String[] datos = partes[3].split(";", -1);

        if (datos.length != 5) {
            return;
        }

        energia.setText(datos[0] + " EN");
        turno.setText(datos[1].replace("_", " "));
        estructuras.setText(datos[2]);
        impactos.setText(datos[3]);
        descubiertas.setText(datos[4]);
    }
}
