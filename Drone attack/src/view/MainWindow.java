/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package view;

import client.GameClient;
import command.*;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.GridLayout;
import java.awt.Dimension;
import javax.swing.*;
import observer.*;
import java.io.IOException;

public class MainWindow extends JFrame {

    private BoardPanel mapaPropio;
    private BoardPanel mapaEnemigo;

    private JTextArea historial;
    private JTextArea notificaciones;
    private JTextField entradaComandos;

    private JLabel energia;
    private JLabel turno;
    private JLabel estructuras;
    private JLabel impactos;
    private JLabel descubiertas;
    private JLabel conexion;

    private final GameClient cliente;
    private final CommandInvoker invocador;
    private final ClientStateSubject subject;

    public MainWindow() {

        subject = new ClientStateSubject();

        cliente = new GameClient(this::recibirMensaje);
        invocador = new CommandInvoker(this::mostrarMensaje);

        configurarVentana();
        crearInterfaz();
        registrarComandos();
        registrarObservadores();

        mostrarMensaje("Bienvenido a Drone Attack.");
        mostrarMensaje("Escribe help para ver los comandos.");
    }

    // Configuracion general de la ventana
    private void configurarVentana() {

        setTitle("Drone Attack - Tactical Operations");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setSize(1350, 800);
        setMinimumSize(new Dimension(1050, 650));

        setLocationRelativeTo(null);
    }

    // Organiza los componentes de la interfaz
    private void crearInterfaz() {

        JPanel principal = new JPanel(new BorderLayout(10, 10));

        principal.setBackground(GameTheme.FONDO);
        principal.setBorder(
                BorderFactory.createEmptyBorder(12, 12, 12, 12));

        JPanel superior = new JPanel(new BorderLayout(5, 10));
        superior.setOpaque(false);

        superior.add(crearEncabezado(), BorderLayout.NORTH);
        superior.add(crearEstadisticas(), BorderLayout.CENTER);

        principal.add(superior, BorderLayout.NORTH);
        principal.add(crearZonaJuego(), BorderLayout.CENTER);
        principal.add(crearConsola(), BorderLayout.SOUTH);

        setContentPane(principal);
    }

    // Encabezado del videojuego
    private JPanel crearEncabezado() {

        JPanel panel = new JPanel(new BorderLayout());

        panel.setBackground(GameTheme.PANEL);
        panel.setBorder(BorderFactory.createEmptyBorder(
                10, 15, 10, 15));

        JLabel titulo = new JLabel("DRONE ATTACK");

        titulo.setFont(GameTheme.TITULO);
        titulo.setForeground(GameTheme.VERDE);

        JLabel subtitulo = new JLabel("TACTICAL OPERATIONS SYSTEM");

        subtitulo.setFont(GameTheme.NORMAL);
        subtitulo.setForeground(GameTheme.SECUNDARIO);

        JPanel textos = new JPanel(new GridLayout(2, 1));
        textos.setOpaque(false);

        textos.add(titulo);
        textos.add(subtitulo);

        conexion = new JLabel("OFFLINE");
        conexion.setFont(GameTheme.SUBTITULO);
        conexion.setForeground(GameTheme.ALERTA);

        panel.add(textos, BorderLayout.WEST);
        panel.add(conexion, BorderLayout.EAST);

        return panel;
    }

    // Panel con las estadisticas del jugador
    private JPanel crearEstadisticas() {

        JPanel panel = new JPanel(new GridLayout(1, 5, 8, 8));
        panel.setOpaque(false);

        energia = crearValor("--");
        turno = crearValor("ESPERANDO");
        estructuras = crearValor("--");
        impactos = crearValor("--");
        descubiertas = crearValor("--");

        panel.add(crearTarjeta("ENERGIA", energia));
        panel.add(crearTarjeta("TURNO", turno));
        panel.add(crearTarjeta("ESTRUCTURAS", estructuras));
        panel.add(crearTarjeta("IMPACTOS", impactos));
        panel.add(crearTarjeta("DESCUBIERTAS", descubiertas));

        return panel;
    }

    private JLabel crearValor(String texto) {

        JLabel etiqueta = new JLabel(texto);

        etiqueta.setFont(GameTheme.SUBTITULO);
        etiqueta.setForeground(GameTheme.VERDE);

        return etiqueta;
    }

    // Crea una tarjeta para cada estadistica
    private JPanel crearTarjeta(String nombre, JLabel valor) {

        JPanel tarjeta = new JPanel(new GridLayout(2, 1, 0, 5));

        tarjeta.setBackground(GameTheme.PANEL);

        tarjeta.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(GameTheme.BORDE),
                BorderFactory.createEmptyBorder(8, 12, 8, 12)));

        JLabel titulo = new JLabel(nombre);

        titulo.setFont(GameTheme.NORMAL);
        titulo.setForeground(GameTheme.SECUNDARIO);

        tarjeta.add(titulo);
        tarjeta.add(valor);

        return tarjeta;
    }

    // Zona de los mapas y el arsenal
    private JPanel crearZonaJuego() {

        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setOpaque(false);

        JPanel mapas = new JPanel(new GridLayout(1, 2, 10, 10));
        mapas.setOpaque(false);

        mapaPropio = new BoardPanel("BASE ALIADA", 10, false);
        mapaEnemigo = new BoardPanel("SECTOR ENEMIGO", 10, true);

        mapas.add(mapaPropio);
        mapas.add(mapaEnemigo);

        panel.add(mapas, BorderLayout.CENTER);
        panel.add(new DronePanel(), BorderLayout.EAST);

        return panel;
    }

    // Consola de comandos y notificaciones
    private JPanel crearConsola() {

        JPanel panel = new JPanel(new BorderLayout(5, 8));
        panel.setOpaque(false);

        historial = crearAreaTexto();
        notificaciones = crearAreaTexto();

        JPanel registros = new JPanel(new GridLayout(1, 2, 10, 10));
        registros.setOpaque(false);

        registros.add(crearRegistro("COMMAND LOG", historial));
        registros.add(crearRegistro("TACTICAL COMMS", notificaciones));

        entradaComandos = new JTextField();

        entradaComandos.setFont(GameTheme.CONSOLA);
        entradaComandos.setBackground(GameTheme.PANEL);
        entradaComandos.setForeground(GameTheme.VERDE);
        entradaComandos.setCaretColor(GameTheme.VERDE);

        entradaComandos.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(GameTheme.VERDE),
                BorderFactory.createEmptyBorder(8, 10, 8, 10)));

        // Ejecuta el comando al presionar Enter
        entradaComandos.addActionListener(e -> ejecutarComando());

        panel.add(registros, BorderLayout.CENTER);
        panel.add(entradaComandos, BorderLayout.SOUTH);

        return panel;
    }

    private JTextArea crearAreaTexto() {

        JTextArea area = new JTextArea(8, 30);

        area.setEditable(false);
        area.setLineWrap(true);
        area.setWrapStyleWord(true);

        area.setFont(GameTheme.CONSOLA);
        area.setBackground(new Color(11, 18, 15));
        area.setForeground(GameTheme.TEXTO);

        return area;
    }

    // Agrega desplazamiento al historial
    private JScrollPane crearRegistro(String titulo, JTextArea area) {

        JScrollPane scroll = new JScrollPane(area);

        scroll.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(GameTheme.BORDE),
                titulo, 0, 0,
                GameTheme.SUBTITULO,
                GameTheme.VERDE));

        scroll.setBackground(GameTheme.FONDO);

        return scroll;
    }

    // Registra los comandos disponibles
    private void registrarComandos() {

        invocador.registrar("place",
                new PlaceCommand(cliente, this::mostrarMensaje));

        invocador.registrar("send",
                new SendDroneCommand(cliente, this::mostrarMensaje));

        invocador.registrar("scan",
                new ScanCommand(cliente, this::mostrarMensaje));

        invocador.registrar("move",
                new MoveDroneCommand(cliente, this::mostrarMensaje));

        invocador.registrar("chat",
                new ChatCommand(cliente, this::mostrarMensaje));

        invocador.registrar("pass",
                new PassTurnCommand(cliente, this::mostrarMensaje));

        invocador.registrar("surrender",
                new SurrenderCommand(cliente, this::mostrarMensaje));

        invocador.registrar("ready",
                new ReadyCommand(cliente, this::mostrarMensaje));

        invocador.registrar("size",
                new SizeCommand(cliente, this::mostrarMensaje));

        invocador.registrar("help",
                new HelpCommand(this::mostrarMensaje));

        invocador.registrar("status",
                new StatusCommand(this::mostrarMensaje,
                        this::obtenerEstado));
    }

    // Lee y ejecuta el comando ingresado
    private void ejecutarComando() {

        String texto = entradaComandos.getText().trim();

        if (texto.isEmpty()) {
            return;
        }

        mostrarMensaje("> " + texto);

        invocador.ejecutar(texto);

        entradaComandos.setText("");
    }

    public void mostrarMensaje(String mensaje) {

        historial.append(mensaje + "\n");
        historial.setCaretPosition(historial.getDocument().getLength());
    }

    public void mostrarNotificacion(String mensaje) {

        notificaciones.append(mensaje + "\n");

        notificaciones.setCaretPosition(
                notificaciones.getDocument().getLength());
    }

    // Distribuye los mensajes recibidos del servidor
    private void recibirMensaje(String mensaje) {

        subject.notificarObservadores(mensaje);

        if (mensaje.startsWith("END|")) {

            cliente.desconectar();

            conexion.setText("OFFLINE");
            conexion.setForeground(GameTheme.ALERTA);

            entradaComandos.setEditable(false);
        }
    }

    // Devuelve las estadisticas actuales
    private String obtenerEstado() {

        return "\n===== ESTADO DEL JUGADOR =====\n"
                + "Energia: " + energia.getText() + "\n"
                + "Turno: " + turno.getText() + "\n"
                + "Estructuras: " + estructuras.getText() + "\n"
                + "Impactos: " + impactos.getText() + "\n"
                + "Descubiertas: " + descubiertas.getText() + "\n";
    }
    
    // Registra los observadores de la interfaz
    private void registrarObservadores() {

        subject.agregarObservador(
                new StatsObserver(energia, turno, estructuras,
                        impactos, descubiertas));

        subject.agregarObservador(
                new MapsObserver(mapaPropio, mapaEnemigo));

        subject.agregarObservador(
                new AlertObserver(this::mostrarNotificacion));
    }
    
    // Conecta con el servidor sin bloquear la ventana
    private void conectarServidor(String ip, int puerto) {

        conexion.setText("CONNECTING");

        new Thread(() -> {

            try {

                cliente.conectar(ip, puerto);

                SwingUtilities.invokeLater(() -> {

                    conexion.setText("ONLINE");
                    conexion.setForeground(GameTheme.VERDE);

                    mostrarMensaje("Conexion establecida.");
                });

            } catch (IOException e) {

                SwingUtilities.invokeLater(() -> {

                    conexion.setText("OFFLINE");
                    conexion.setForeground(GameTheme.ALERTA);

                    mostrarMensaje("No se pudo conectar al servidor.");
                });
            }

        }).start();
    }
    
        public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            MainWindow ventana = new MainWindow();

            ventana.setVisible(true);

            ventana.conectarServidor("localhost", 5050);
        });
    }
}
