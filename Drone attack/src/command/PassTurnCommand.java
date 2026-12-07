/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package command;

import client.GameClient;
import java.util.function.Consumer;

public class PassTurnCommand implements Command {

    private final GameClient cliente;
    private final Consumer<String> mostrarMensaje;

    public PassTurnCommand(GameClient cliente,
                           Consumer<String> mostrarMensaje) {
        this.cliente = cliente;
        this.mostrarMensaje = mostrarMensaje;
    }

    @Override
    public void execute(String[] args) {

        // Este comando no necesita argumentos
        if (args.length != 0) {
            mostrarMensaje.accept("Uso: pass");
            return;
        }

        cliente.enviar("CMD|pass");
    }
}
