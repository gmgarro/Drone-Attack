/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package command;

import client.GameClient;
import java.util.function.Consumer;

public class MoveDroneCommand implements Command {

    private final GameClient cliente;
    private final Consumer<String> mostrarMensaje;

    public MoveDroneCommand(GameClient cliente,
                            Consumer<String> mostrarMensaje) {
        this.cliente = cliente;
        this.mostrarMensaje = mostrarMensaje;
    }

    @Override
    public void execute(String[] args) {

        if (args.length != 3) {
            mostrarMensaje.accept("Uso: move <id> <x> <y>");
            return;
        }

        try {
            int id = Integer.parseInt(args[0]);
            int x = Integer.parseInt(args[1]);
            int y = Integer.parseInt(args[2]);

            // Solicita el movimiento del dron
            cliente.enviar("CMD|move " + id + " " + x + " " + y);

        } catch (NumberFormatException e) {
            mostrarMensaje.accept("El id y las coordenadas deben ser enteros.");
        }
    }
}
