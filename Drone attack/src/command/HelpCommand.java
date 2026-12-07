/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package command;

import java.util.function.Consumer;

public class HelpCommand implements Command {

    private final Consumer<String> mostrarMensaje;

    public HelpCommand(Consumer<String> mostrarMensaje) {
        this.mostrarMensaje = mostrarMensaje;
    }

    @Override
    public void execute(String[] args) {

        if (args.length != 0) {
            mostrarMensaje.accept("Uso: help");
            return;
        }

        // Muestra los comandos disponibles
        String ayuda = "\n===== COMANDOS DISPONIBLES =====\n"
                + "size <tamano> - Cambiar tamano del mapa\n"
                + "place <estructura> <x> <y> - Colocar estructura\n"
                + "ready - Confirmar preparacion\n"
                + "send <dron> <x> <y> - Enviar dron\n"
                + "move <id> <x> <y> - Mover dron\n"
                + "scan <x> <y> - Escanear zona enemiga\n"
                + "status - Ver estado de la partida\n"
                + "chat <mensaje> - Enviar mensaje\n"
                + "pass - Terminar turno\n"
                + "surrender - Rendirse\n"
                + "help - Mostrar comandos\n"
                + "\nEstructuras: cuartel, radar, torre, deposito\n"
                + "Drones: bomb, explosive, sniper, multishot\n"
                + "================================\n";

        mostrarMensaje.accept(ayuda);
    }
}
