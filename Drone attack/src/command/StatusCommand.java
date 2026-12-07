/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package command;

import java.util.function.Consumer;
import java.util.function.Supplier;

public class StatusCommand implements Command {

    private final Consumer<String> mostrarMensaje;
    private final Supplier<String> obtenerEstado;

    public StatusCommand(Consumer<String> mostrarMensaje,
                         Supplier<String> obtenerEstado) {
        this.mostrarMensaje = mostrarMensaje;
        this.obtenerEstado = obtenerEstado;
    }

    @Override
    public void execute(String[] args) {

        if (args.length != 0) {
            mostrarMensaje.accept("Uso: status");
            return;
        }

        // Muestra el estado actual del jugador
        mostrarMensaje.accept(obtenerEstado.get());
    }
}
