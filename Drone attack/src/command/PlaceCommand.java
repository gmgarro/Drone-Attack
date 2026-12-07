/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package command;

import client.GameClient;
import java.util.function.Consumer;

public class PlaceCommand implements Command {

    private final GameClient cliente;
    private final Consumer<String> mostrarMensaje;

    public PlaceCommand(GameClient cliente,
                        Consumer<String> mostrarMensaje) {
        this.cliente = cliente;
        this.mostrarMensaje = mostrarMensaje;
    }

    @Override
    public void execute(String[] args) {

        // Verifica que se ingresen los argumentos necesarios
        if (args.length != 3) {
            mostrarMensaje.accept("Uso: place <estructura> <x> <y>");
            return;
        }

        try {
            String estructura = args[0].toLowerCase();
            int x = Integer.parseInt(args[1]);
            int y = Integer.parseInt(args[2]);

            // Envia la solicitud al servidor
            cliente.enviar("CMD|place " + estructura + " " + x + " " + y);

        } catch (NumberFormatException e) {
            mostrarMensaje.accept("Las coordenadas deben ser numeros enteros.");
        }
    }
}
