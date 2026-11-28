package homecontrol.decorator;

import homecontrol.abstracciones.Dispositivo;
import homecontrol.automatizacion.HubCentral;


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
