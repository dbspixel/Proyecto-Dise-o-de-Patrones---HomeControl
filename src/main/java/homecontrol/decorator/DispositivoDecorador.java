package homecontrol.decorator;

import homecontrol.abstracciones.Dispositivo;
import homecontrol.automatizacion.HubCentral;

/**
 * Decorador abstracto: ES un Dispositivo y TIENE un Dispositivo.
 * Sin inyeccion de dependencias: localiza el dispositivo a decorar en el
 * HubCentral (Singleton) por su nombre y se registra en su lugar, de modo que
 * varios decoradores se pueden apilar sobre el mismo dispositivo.
 */
public abstract class DispositivoDecorador extends Dispositivo {

    protected final Dispositivo envuelto;

    protected DispositivoDecorador(String nombreDispositivo) {
        super(nombreDispositivo, "");
        Dispositivo base = HubCentral.getInstancia().buscarPorNombre(nombreDispositivo);
        if (base == null) {
            throw new IllegalArgumentException("No existe en el hub: " + nombreDispositivo);
        }
        this.envuelto = base;
    }

    /** Sustituye al dispositivo original dentro del hub. */
    protected void registrarEnHub() {
        HubCentral.getInstancia().reemplazarDispositivo(getNombre(), this);
    }

    @Override
    public String getNombre() {
        return envuelto.getNombre();
    }

    @Override
    public String getUbicacion() {
        return envuelto.getUbicacion();
    }

    @Override
    public void ejecutarAccion() {
        envuelto.ejecutarAccion();
    }
}
