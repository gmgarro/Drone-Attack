/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package observer;

import java.util.function.Consumer;

public class AlertObserver implements GameObserver {

    private final Consumer<String> mostrarNotificacion;

    public AlertObserver(Consumer<String> mostrarNotificacion) {
        this.mostrarNotificacion = mostrarNotificacion;
    }

    @Override
    public void actualizar(String mensaje) {

        // Separa el tipo de mensaje de su contenido
        String[] partes = mensaje.split("\\|", 2);

        if (partes.length != 2) {
            return;
        }

        switch (partes[0]) {

            case "ALERT":
                mostrarNotificacion.accept("[ALERTA] " + partes[1]);
                break;

            case "CHAT":
                mostrarNotificacion.accept("[CHAT] " + partes[1]);
                break;

            case "END":
                mostrarNotificacion.accept("[FIN] " + partes[1]);
                break;
        }
    }
}