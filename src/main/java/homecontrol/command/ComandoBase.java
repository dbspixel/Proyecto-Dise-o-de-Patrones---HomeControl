package homecontrol.command;

import homecontrol.abstracciones.Dispositivo;
import homecontrol.automatizacion.HubCentral;

/**
 * Base de los comandos. El receptor NO se inyecta: el comando guarda solo el
 * nombre y lo busca en el HubCentral (Singleton) cada vez que se ejecuta.
 */
public abstract class ComandoBase implements Comando {

    protected final String nombreDispositivo;

    protected ComandoBase(String nombreDispositivo) {
        this.nombreDispositivo = nombreDispositivo;
    }

    protected <T> T receptor(Class<T> capacidad) {
        Dispositivo d = HubCentral.getInstancia().buscarPorNombre(nombreDispositivo);
        if (d == null) {
            throw new IllegalStateException("Dispositivo no registrado en el hub: " + nombreDispositivo);
        }
        if (!capacidad.isInstance(d)) {
            throw new IllegalStateException(nombreDispositivo + " no soporta " + capacidad.getSimpleName());
        }
        return capacidad.cast(d);
    }
}
