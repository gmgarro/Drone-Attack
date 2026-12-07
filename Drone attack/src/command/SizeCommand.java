/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package command;

import client.GameClient;
import java.util.function.Consumer;

public class SizeCommand implements Command {

    private final GameClient cliente;
    private final Consumer<String> mostrarMensaje;

    public SizeCommand(GameClient cliente,
                       Consumer<String> mostrarMensaje) {
        this.cliente = cliente;
        this.mostrarMensaje = mostrarMensaje;
    }

    @Override
    public void execute(String[] args) {

        if (args.length != 1) {
            mostrarMensaje.accept("Uso: size <tamano>");
            return;
        }

        try {
            int tamano = Integer.parseInt(args[0]);

            // Solicita el cambio de tamano del tablero
            cliente.enviar("CMD|size " + tamano);

        } catch (NumberFormatException e) {
            mostrarMensaje.accept("El tamano debe ser un numero entero.");
        }
    }
}
