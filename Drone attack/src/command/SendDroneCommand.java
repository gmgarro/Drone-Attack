/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package command;

import client.GameClient;
import java.util.function.Consumer;

public class SendDroneCommand implements Command {

    private final GameClient cliente;
    private final Consumer<String> mostrarMensaje;

    public SendDroneCommand(GameClient cliente,
                            Consumer<String> mostrarMensaje) {
        this.cliente = cliente;
        this.mostrarMensaje = mostrarMensaje;
    }

    @Override
    public void execute(String[] args) {

        // El sniper puede recibir una direccion adicional
        if (args.length != 3 && args.length != 4) {
            mostrarMensaje.accept("Uso: send <dron> <x> <y> [direccion]");
            return;
        }

        try {
            String tipo = args[0].toLowerCase();
            int x = Integer.parseInt(args[1]);
            int y = Integer.parseInt(args[2]);

            String mensaje = "CMD|send " + tipo + " " + x + " " + y;

            if (args.length == 4) {

                if (!tipo.equals("sniper")) {
                    mostrarMensaje.accept("Solo el sniper recibe una direccion.");
                    return;
                }

                mensaje += " " + args[3].toLowerCase();
            }

            cliente.enviar(mensaje);

        } catch (NumberFormatException e) {
            mostrarMensaje.accept("Las coordenadas deben ser numeros enteros.");
        }
    }
}
