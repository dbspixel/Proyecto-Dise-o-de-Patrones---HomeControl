package homecontrol.dispositivos;

import homecontrol.abstracciones.Dispositivo;
import homecontrol.state.EstadoApagado;
import homecontrol.state.IEstado;

/** Contexto del patron State: delega su comportamiento en el estado actual. */
public class LuzIntenligente extends Dispositivo {

    private IEstado estado = new EstadoApagado();

    public LuzIntenligente(String nombre, String ubicacion) {
        super(nombre, ubicacion);
    }

    @Override
    public void ejecutarAccion() {
        encender();
    }

    public void encender() {
        if (estado.getNombre().equals("ENCENDIDO")) {
            System.out.println(getNombre() + " ya estaba encendida.");
            return;
        }
        estado = estado.siguiente();
        System.out.println(getNombre() + " encendida.");
    }

    public void apagar() {
        if (estado.getNombre().equals("APAGADO")) {
            System.out.println(getNombre() + " ya estaba apagada.");
            return;
        }
        estado = estado.siguiente();
        System.out.println(getNombre() + " apagada.");
    }

    /** Solicitud que cambia de comportamiento segun el estado (State). */
    public void alternar() {
        estado.manejarSolicitud();
        estado = estado.siguiente();
    }

    public String getEstado() {
        return estado.getNombre();
    }
}
