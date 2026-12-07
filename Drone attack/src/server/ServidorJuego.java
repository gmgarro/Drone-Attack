package server;

import config.GameConfig;
import model.JugadorState;
import model.TipoEstructura;
import model.drones.Dron;
import model.drones.DronFactory;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;

public class ServidorJuego {
    private static final int PUERTO = 5050;
    private final JugadorState[] jugadores = new JugadorState[2];
    private final PrintWriter[] salidas = new PrintWriter[2];
    private int turnoActual = 0; // 0 = Jugador 1, 1 = Jugador 2
    private boolean batallaIniciada = false;
    private boolean juegoTerminado = false;
    private Timer timerTurno;

    public static void main(String[] args) throws IOException {
        new ServidorJuego().iniciar();
    }

    public void iniciar() throws IOException {
        GameConfig cfg = GameConfig.getInstance();
        ServerSocket serverSocket = new ServerSocket(PUERTO);
        System.out.println("Servidor DroneAttack iniciado en puerto " + PUERTO);

        for (int i = 0; i < 2; i++) {
            Socket socket = serverSocket.accept();
            jugadores[i] = new JugadorState(i, cfg.getMapSize(), cfg.getInitialEnergy());
            salidas[i] = new PrintWriter(socket.getOutputStream(), true);
            int jugadorIdx = i;
            new Thread(() -> escucharCliente(jugadorIdx, socket)).start();
            salidas[i].println("ALERT|Conectado como Jugador " + (i + 1)
                    + ". Opcional: 'size <5-15>'. Coloca tus 4 estructuras (cuartel, radar, torre, deposito) y escribe 'ready'.");
        }
    }

    private void escucharCliente(int idx, Socket socket) {
        try (BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()))) {
            String linea;
            while ((linea = in.readLine()) != null && !juegoTerminado) {
                procesarMensaje(idx, linea.trim());
            }
        } catch (IOException e) {
            System.out.println("Jugador " + (idx + 1) + " desconectado.");
            if (!juegoTerminado) {
                finalizarJuego(1 - idx, "El oponente se desconectó.");
            }
        }
    }

    private synchronized void procesarMensaje(int idx, String msg) {
        if (juegoTerminado) return;
        int rival = 1 - idx;

        // 1. Chat en tiempo real (funciona en cualquier turno y no interfiere)
        if (msg.startsWith("CHAT|")) {
            String texto = msg.substring(5);
            if (salidas[rival] != null) {
                salidas[rival].println("CHAT|[Enemigo]: " + texto);
            }
            return;
        }

        if (!msg.startsWith("CMD|")) return;
        String[] partes = msg.substring(4).split("\\s+");
        String cmd = partes[0].toLowerCase();

        // 2. Rendición manual
        if (cmd.equals("surrender")) {
            finalizarJuego(rival, "El oponente se ha rendido.");
            return;
        }

        // 3. Fase de Preparación
        if (!batallaIniciada) {
            manejarFasePreparacion(idx, cmd, partes);
            return;
        }

        // 4. Fase de Batalla: validar turno
        if (idx != turnoActual) {
            salidas[idx].println("ALERT|No es tu turno.");
            return;
        }

        JugadorState atacante = jugadores[idx];
        JugadorState defensor = jugadores[rival];
        GameConfig cfg = GameConfig.getInstance();

        switch (cmd) {
            case "send":
                ejecutarAtaque(idx, rival, partes);
                break;

            case "scan":
                if (!atacante.tablero.tieneEstructuraActiva(TipoEstructura.RADAR)) {
                    salidas[idx].println("ALERT|Tu Radar fue destruido. No puedes escanear.");
                    return;
                }
                if (atacante.energia < cfg.getScanCost()) {
                    salidas[idx].println("ALERT|Energía insuficiente para escanear (requiere " + cfg.getScanCost() + ").");
                    return;
                }
                try {
                    int sx = Integer.parseInt(partes[1]);
                    int sy = Integer.parseInt(partes[2]);
                    if (!defensor.tablero.enRango(sx, sy)) {
                        salidas[idx].println("ALERT|Coordenadas fuera del mapa.");
                        return;
                    }
                    atacante.energia -= cfg.getScanCost();
                    int detectadas = defensor.tablero.escanearZona(sx, sy);
                    salidas[idx].println("ALERT|Escaneo completado en (" + sx + "," + sy + "). Estructuras detectadas: " + detectadas);
                    if (detectadas > 0) {
                        salidas[rival].println("ALERT|Tu radar detecta un dron enemigo.");
                    }
                    enviarEstadoAmbos();
                } catch (Exception e) {
                    salidas[idx].println("ALERT|Uso: scan x y");
                }
                break;

            case "move":
                try {
                    if (partes.length != 4) {
                        salidas[idx].println("ALERT|Uso: move <droneId> x y");
                        return;
                    }
                    String droneId = partes[1].toUpperCase();
                    int mx = Integer.parseInt(partes[2]);
                    int my = Integer.parseInt(partes[3]);
                    Dron d = atacante.dronesActivos.get(droneId);

                    if (d == null) {
                        salidas[idx].println("ALERT|Dron no encontrado: " + droneId);
                        return;
                    }
                    if (!defensor.tablero.enRango(mx, my)) {
                        salidas[idx].println("ALERT|Coordenadas fuera del mapa.");
                        return;
                    }
                    if (atacante.energia < cfg.getMoveCost()) {
                        salidas[idx].println("ALERT|Energía insuficiente para mover (requiere " + cfg.getMoveCost() + ").");
                        return;
                    }

                    atacante.energia -= cfg.getMoveCost();
                    d.mover(mx, my);
                    salidas[idx].println("ALERT|Dron " + droneId + " reubicado en (" + mx + "," + my + ").");

                    // Si el rival tiene radar activo y la zona fue escaneada, alerta al enemigo
                    if (defensor.tablero.tieneEstructuraActiva(TipoEstructura.RADAR)
                            && defensor.tablero.esCeldaRevelada(mx, my)) {
                        salidas[rival].println("ALERT|Tu radar detecta un dron enemigo.");
                    }
                    enviarEstadoAmbos();
                } catch (Exception e) {
                    salidas[idx].println("ALERT|Uso: move <droneId> x y");
                }
                break;

            case "endturn":
            case "pass":
                cambiarTurno();
                break;

            default:
                salidas[idx].println("ALERT|Comando no reconocido en batalla.");
        }
    }

    private void manejarFasePreparacion(int idx, String cmd, String[] partes) {
        GameConfig cfg = GameConfig.getInstance();

        if (cmd.equals("size") && partes.length == 2) {
            if (jugadores[0] == null || jugadores[1] == null) {
                salidas[idx].println("ALERT|Espera a que ambos jugadores se conecten para cambiar el tamaño.");
                return;
            }
            if (jugadores[0].tablero.contarEstructurasActivas() > 0 || jugadores[1].tablero.contarEstructurasActivas() > 0) {
                salidas[idx].println("ALERT|No puedes cambiar el tamaño después de colocar estructuras.");
                return;
            }
            try {
                int nuevoTam = Integer.parseInt(partes[1]);
                if (nuevoTam < 5 || nuevoTam > 15) {
                    salidas[idx].println("ALERT|El tamaño permitido es entre 5 y 15.");
                    return;
                }
                cfg.setMapSize(nuevoTam);
                jugadores[0] = new JugadorState(0, nuevoTam, cfg.getInitialEnergy());
                jugadores[1] = new JugadorState(1, nuevoTam, cfg.getInitialEnergy());
                broadcast("ALERT|Tamaño del mapa configurado a " + nuevoTam + "x" + nuevoTam + ".");
                enviarEstadoAmbos();
            } catch (NumberFormatException e) {
                salidas[idx].println("ALERT|Uso: size <5-15>");
            }
        } else if (cmd.equals("place") && partes.length == 4) {
            try {
                TipoEstructura tipo = TipoEstructura.valueOf(partes[1].toUpperCase());
                int x = Integer.parseInt(partes[2]);
                int y = Integer.parseInt(partes[3]);
                if (jugadores[idx].tablero.colocarEstructura(tipo, x, y)) {
                    salidas[idx].println("ALERT|Estructura " + tipo + " colocada en (" + x + "," + y + ").");
                    enviarEstadoAmbos();
                } else {
                    salidas[idx].println("ALERT|Coordenada inválida u ocupada.");
                }
            } catch (Exception e) {
                salidas[idx].println("ALERT|Uso: place <cuartel|radar|torre|deposito> x y");
            }
        } else if (cmd.equals("ready")) {
            if (!jugadores[idx].tablero.tieneTodasLasEstructurasMinimas()) {
                salidas[idx].println("ALERT|Debes colocar al menos 1 cuartel, 1 radar, 1 torre y 1 deposito.");
                return;
            }
            jugadores[idx].listoParaBatalla = true;
            salidas[idx].println("ALERT|Listo para la batalla. Esperando al oponente...");
            if (jugadores[0] != null && jugadores[1] != null
                    && jugadores[0].listoParaBatalla && jugadores[1].listoParaBatalla) {
                batallaIniciada = true;
                broadcast("ALERT|¡Comienza la batalla! Turno del Jugador 1 (" + cfg.getTurnTimeSeconds() + "s).");
                iniciarTemporizadorTurno();
                enviarEstadoAmbos();
            }
        } else {
            salidas[idx].println("ALERT|Fase de preparación: usa 'size <5-15>', 'place <tipo> x y' o 'ready'.");
        }
    }

    private void ejecutarAtaque(int idx, int rival, String[] partes) {
        if (partes.length != 4) {
            salidas[idx].println("ALERT|Uso: send <bomb|explosive|sniper|multishot> x y");
            return;
        }
        JugadorState atacante = jugadores[idx];
        JugadorState defensor = jugadores[rival];
        GameConfig cfg = GameConfig.getInstance();

        if (!atacante.tablero.tieneEstructuraActiva(TipoEstructura.CUARTEL)) {
            salidas[idx].println("ALERT|Tu Cuartel fue destruido. No puedes enviar drones.");
            return;
        }
        if (atacante.dronesActivos.size() >= cfg.getMaxDrones()) {
            salidas[idx].println("ALERT|Has alcanzado el límite máximo de " + cfg.getMaxDrones() + " drones.");
            return;
        }

        String tipo = partes[1].toLowerCase();
        if (tipo.equals("sniper") && !atacante.tablero.tieneEstructuraActiva(TipoEstructura.TORRE)) {
            salidas[idx].println("ALERT|Tu Torre de comunicación fue destruida. No puedes usar SniperDrone.");
            return;
        }

        try {
            int tx = Integer.parseInt(partes[2]);
            int ty = Integer.parseInt(partes[3]);
            if (!defensor.tablero.enRango(tx, ty)) {
                salidas[idx].println("ALERT|Coordenadas fuera del mapa.");
                return;
            }
            if (tipo.equals("sniper") && (tx > 6 || ty > 6)) {
                salidas[idx].println("ALERT|SniperDrone tiene alcance máximo de 6 celdas.");
                return;
            }

            Dron dron = DronFactory.crearDron(tipo, tx, ty);
            if (atacante.energia < dron.getCostoEnergia()) {
                salidas[idx].println("ALERT|Energía insuficiente para " + tipo + " (requiere " + dron.getCostoEnergia() + ").");
                return;
            }

            atacante.energia -= dron.getCostoEnergia();
            atacante.dronesActivos.put(dron.getId(), dron);

            boolean tieneDeposito = atacante.tablero.tieneEstructuraActiva(TipoEstructura.DEPOSITO);
            List<int[]> celdasImpacto = dron.calcularCeldasObjetivo(tx, ty, cfg.getMapSize());

            salidas[idx].println("ALERT|Dron " + dron.getId() + " (" + tipo + ") desplegado hacia (" + tx + "," + ty + ").");
            salidas[rival].println("ALERT|¡Tu base ha sido atacada!");

            for (int[] celda : celdasImpacto) {
                boolean destruyo = defensor.tablero.recibirImpacto(celda[0], celda[1], tieneDeposito);
                if (destruyo) {
                    atacante.impactosRealizados++;
                    salidas[idx].println("ALERT|¡Has destruido una estructura enemiga!");
                }
            }

            enviarEstadoAmbos();

            if (defensor.tablero.contarEstructurasActivas() == 0) {
                finalizarJuego(idx, "¡Todas las estructuras enemigas fueron destruidas!");
            }
        } catch (NumberFormatException e) {
            salidas[idx].println("ALERT|Coordenadas inválidas. Uso: send <tipo> x y");
        } catch (IllegalArgumentException e) {
            salidas[idx].println("ALERT|" + e.getMessage());
        }
    }

    private synchronized void cambiarTurno() {
        if (juegoTerminado) return;
        turnoActual = 1 - turnoActual;
        GameConfig cfg = GameConfig.getInstance();
        jugadores[turnoActual].energia = cfg.getInitialEnergy();
        broadcast("ALERT|Cambio de turno. Turno del Jugador " + (turnoActual + 1) + " (" + cfg.getTurnTimeSeconds() + "s).");
        iniciarTemporizadorTurno();
        enviarEstadoAmbos();
    }

    private void iniciarTemporizadorTurno() {
        if (timerTurno != null) {
            timerTurno.cancel();
        }
        timerTurno = new Timer(true);
        long delayMs = GameConfig.getInstance().getTurnTimeSeconds() * 1000L;
        timerTurno.schedule(new TimerTask() {
            @Override
            public void run() {
                synchronized (ServidorJuego.this) {
                    if (batallaIniciada && !juegoTerminado) {
                        broadcast("ALERT|Tiempo de turno agotado.");
                        cambiarTurno();
                    }
                }
            }
        }, delayMs);
    }

    private void enviarEstadoAmbos() {
        for (int i = 0; i < 2; i++) {
            int rival = 1 - i;
            if (salidas[i] == null || jugadores[i] == null || jugadores[rival] == null) continue;
            String esMiTurno = (batallaIniciada && turnoActual == i) ? "TU_TURNO" : "TURNO_ENEMIGO";
            String stats = jugadores[i].energia + ";"
                    + esMiTurno + ";"
                    + jugadores[i].tablero.contarEstructurasActivas() + ";"
                    + jugadores[i].impactosRealizados + ";"
                    + jugadores[rival].tablero.contarZonasReveladas();

            String payload = "STATE|"
                    + jugadores[i].tablero.serializarMapaPropio() + "|"
                    + jugadores[rival].tablero.serializarMapaParaEnemigo() + "|"
                    + stats;
            salidas[i].println(payload);
        }
    }

    private synchronized void finalizarJuego(int ganadorIdx, String motivo) {
        if (juegoTerminado) return;
        juegoTerminado = true;
        if (timerTurno != null) {
            timerTurno.cancel();
        }
        broadcast("END|Ganador: Jugador " + (ganadorIdx + 1) + ". " + motivo);
    }

    private void broadcast(String msg) {
        for (PrintWriter out : salidas) {
            if (out != null) out.println(msg);
        }
    }
}