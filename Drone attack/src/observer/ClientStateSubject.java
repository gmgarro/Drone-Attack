/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package observer;

import java.util.ArrayList;
import java.util.List;

public class ClientStateSubject {

    private final List<GameObserver> observadores;

    public ClientStateSubject() {
        observadores = new ArrayList<>();
    }

    // Agrega un observador a la lista
    public void agregarObservador(GameObserver observador) {

        if (observador != null && !observadores.contains(observador)) {
            observadores.add(observador);
        }
    }

    // Elimina un observador de la lista
    public void eliminarObservador(GameObserver observador) {

        observadores.remove(observador);
    }

    // Notifica a todos los observadores registrados
    public void notificarObservadores(String mensaje) {

        for (GameObserver observador : observadores) {
            observador.actualizar(mensaje);
        }
    }
}
