/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package client;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.function.Consumer;
import javax.swing.SwingUtilities;

public class GameClient {

    private Socket socket;
    private BufferedReader entrada;
    private PrintWriter salida;

    private final Consumer<String> receptor;

    public GameClient(Consumer<String> receptor) {
        this.receptor = receptor;
    }

    // Conecta el cliente con el servidor
    public void conectar(String ip, int puerto) throws IOException {
        socket = new Socket(ip, puerto);

        entrada = new BufferedReader(
                new InputStreamReader(socket.getInputStream(), "UTF-8"));

        salida = new PrintWriter(
                socket.getOutputStream(), true, 
                java.nio.charset.StandardCharsets.UTF_8);

        escucharServidor();
    }

    // Envia un mensaje al servidor
    public void enviar(String mensaje) {
        if (salida != null && socket != null && !socket.isClosed()) {
            salida.println(mensaje);
        }
    }

    // Escucha los mensajes sin bloquear la ventana
    private void escucharServidor() {
        Thread hilo = new Thread(() -> {
            try {
                String mensaje;

                while ((mensaje = entrada.readLine()) != null) {
                    notificar(mensaje);
                }

            } catch (IOException e) {
                if (!socket.isClosed()) {
                    notificar("ALERT|Se perdio la conexion con el servidor.");
                }
            } finally {
                desconectar();
            }
        });

        hilo.start();
    }

    // Pasa los mensajes al hilo de la interfaz
    private void notificar(String mensaje) {
        SwingUtilities.invokeLater(() -> {
            receptor.accept(mensaje);
        });
    }

    // Cierra la conexion con el servidor
    public void desconectar() {
        try {
            if (socket != null && !socket.isClosed()) {
                socket.close();
            }
        } catch (IOException e) {
            System.out.println("Error al cerrar la conexion.");
        }
    }
}
