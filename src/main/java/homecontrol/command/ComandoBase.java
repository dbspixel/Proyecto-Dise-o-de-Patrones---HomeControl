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

    /** Localiza el dispositivo en el hub por su nombre (sin inyeccion de dependencias). */
    protected Dispositivo receptor() {
        Dispositivo d = HubCentral.getInstancia().buscarPorNombre(nombreDispositivo);
        if (d == null) {
            throw new IllegalStateException("Dispositivo no registrado en el hub: " + nombreDispositivo);
        }
        return d;
    }
}
