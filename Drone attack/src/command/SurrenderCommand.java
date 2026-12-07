/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package command;

import client.GameClient;
import java.util.function.Consumer;

public class SurrenderCommand implements Command {

    private final GameClient cliente;
    private final Consumer<String> mostrarMensaje;

    public SurrenderCommand(GameClient cliente,
                            Consumer<String> mostrarMensaje) {
        this.cliente = cliente;
        this.mostrarMensaje = mostrarMensaje;
    }

    @Override
    public void execute(String[] args) {

        if (args.length != 0) {
            mostrarMensaje.accept("Uso: surrender");
            return;
        }

        // Informa al servidor que el jugador se rinde
        cliente.enviar("CMD|surrender");
    }
}
