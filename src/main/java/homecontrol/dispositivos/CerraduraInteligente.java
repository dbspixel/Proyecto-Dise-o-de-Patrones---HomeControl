package homecontrol.dispositivos;

import homecontrol.abstracciones.Dispositivo;
import homecontrol.abstracciones.IBloqueable;

public class CerraduraInteligente extends Dispositivo implements IBloqueable {

    public CerraduraInteligente(String nombre, String ubicacion) {
        super(nombre, ubicacion);
    }

    @Override
    public void ejecutarAccion() {
        bloquear();
    }

    @Override
    public void bloquear() {
        System.out.println(getNombre() + " bloqueada.");
    }

    @Override
    public void desbloquear() {
        System.out.println(getNombre() + " desbloqueada.");
    }
}
