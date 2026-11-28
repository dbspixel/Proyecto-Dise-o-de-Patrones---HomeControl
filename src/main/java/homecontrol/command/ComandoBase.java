package homecontrol.command;

import homecontrol.abstracciones.Dispositivo;
import homecontrol.automatizacion.HubCentral;


public abstract class ComandoBase implements Comando {

    protected final String nombreDispositivo;

    protected ComandoBase(String nombreDispositivo) {
        this.nombreDispositivo = nombreDispositivo;
    }


    protected Dispositivo receptor() {
        Dispositivo d = HubCentral.getInstancia().buscarPorNombre(nombreDispositivo);
        if (d == null) {
            throw new IllegalStateException("Dispositivo no registrado en el hub: " + nombreDispositivo);
        }
        return d;
    }
}
