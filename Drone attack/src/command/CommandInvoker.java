/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package command;

import java.util.HashMap;
import java.util.Map;
import java.util.Arrays;
import java.util.function.Consumer;

public class CommandInvoker {

    private final Map<String, Command> comandos;
    private final Consumer<String> mostrarMensaje;

    public CommandInvoker(Consumer<String> mostrarMensaje) {
        comandos = new HashMap<>();
        this.mostrarMensaje = mostrarMensaje;
    }

    // Registra los comandos disponibles
    public void registrar(String nombre, Command comando) {
        comandos.put(nombre, comando);
    }

    // Busca y ejecuta el comando ingresado
    public void ejecutar(String texto) {

        if (texto == null || texto.trim().isEmpty()) {
            return;
        }

        String[] partes = texto.trim().split("\\s+");

        String nombre = partes[0].toLowerCase();

        Command comando = comandos.get(nombre);

        if (comando == null) {
            mostrarMensaje.accept("Comando desconocido. Escribe help.");
            return;
        }

        String[] args = Arrays.copyOfRange(partes, 1, partes.length);

        comando.execute(args);
    }
}
