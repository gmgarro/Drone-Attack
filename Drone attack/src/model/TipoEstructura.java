package model;

public enum TipoEstructura {
    CUARTEL("C"),      // Provee drones; si cae, no puede enviar drones
    RADAR("R"),        // Permite escanear 3x3; si cae, pierde escaneo
    TORRE("T"),        // Necesaria para drones de largo alcance (SniperDrone)
    DEPOSITO("D");     // Aumenta poder de ataque; su caída reduce el daño

    private final String simbolo;
    TipoEstructura(String simbolo) { this.simbolo = simbolo; }
    public String getSimbolo() { return simbolo; }
}