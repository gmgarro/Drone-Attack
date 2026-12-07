/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package command;

import client.GameClient;
import java.util.function.Consumer;

public class ScanCommand implements Command {

    private final GameClient cliente;
    private final Consumer<String> mostrarMensaje;

    public ScanCommand(GameClient cliente,
                       Consumer<String> mostrarMensaje) {
        this.cliente = cliente;
        this.mostrarMensaje = mostrarMensaje;
    }

    @Override
    public void execute(String[] args) {

        // Verifica que se ingresen las dos coordenadas
        if (args.length != 2) {
            mostrarMensaje.accept("Uso: scan <x> <y>");
            return;
        }

        try {
            int x = Integer.parseInt(args[0]);
            int y = Integer.parseInt(args[1]);

            cliente.enviar("CMD|scan " + x + " " + y);

        } catch (NumberFormatException e) {
            mostrarMensaje.accept("Las coordenadas deben ser numeros enteros.");
        }
    }
}
