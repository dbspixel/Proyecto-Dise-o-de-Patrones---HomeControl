package homecontrol.dispositivos;

import homecontrol.abstracciones.Dispositivo;

/** Cerradura inteligente (hoja del Composite). */
public class CerraduraInteligente extends Dispositivo {

    public CerraduraInteligente(String nombre, String ubicacion) {
        super(nombre, ubicacion);
    }

    @Override
    public void ejecutarAccion() {
        bloquear();
    }

    public void bloquear() {
        System.out.println(getNombre() + " bloqueada.");
    }

    public void desbloquear() {
        System.out.println(getNombre() + " desbloqueada.");
    }
}
