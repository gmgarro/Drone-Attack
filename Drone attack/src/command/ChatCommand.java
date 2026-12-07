/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package command;

import client.GameClient;
import java.util.function.Consumer;

public class ChatCommand implements Command {

    private final GameClient cliente;
    private final Consumer<String> mostrarMensaje;

    public ChatCommand(GameClient cliente,
                       Consumer<String> mostrarMensaje) {
        this.cliente = cliente;
        this.mostrarMensaje = mostrarMensaje;
    }

    @Override
    public void execute(String[] args) {

        // Verifica que el mensaje no este vacio
        if (args.length == 0) {
            mostrarMensaje.accept("Uso: chat <mensaje>");
            return;
        }

        String mensaje = String.join(" ", args);

        cliente.enviar("CHAT|" + mensaje);
    }
}
