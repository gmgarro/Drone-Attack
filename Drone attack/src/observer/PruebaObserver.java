/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package observer;

public class PruebaObserver {

    public static void main(String[] args) {

        ClientStateSubject subject = new ClientStateSubject();

        // Observadores de prueba
        GameObserver observador1 = mensaje ->
                System.out.println("Observador 1: " + mensaje);

        GameObserver observador2 = mensaje ->
                System.out.println("Observador 2: " + mensaje);

        subject.agregarObservador(observador1);
        subject.agregarObservador(observador2);

        subject.notificarObservadores("Partida iniciada");

        // Prueba eliminando un observador
        subject.eliminarObservador(observador1);

        subject.notificarObservadores("Turno actualizado");
    }
}
