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

        // Solo procesa mensajes de estado
        if (!mensaje.startsWith("STATE|")) {
            return;
        }

        String contenido = mensaje.substring(6);
        String[] datos = contenido.split(";", -1);

        if (datos.length != 7) {
            return;
        }

        // Actualiza las estadisticas de la ventana
        energia.setText(datos[0] + " EN");
        turno.setText(datos[1]);
        estructuras.setText(datos[2]);
        impactos.setText(datos[3]);
        descubiertas.setText(datos[4]);
    }
}
