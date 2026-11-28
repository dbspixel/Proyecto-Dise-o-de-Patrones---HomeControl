package homecontrol.bridge;

/** Abstraccion refinada: agrega funciones programadas sobre el mismo puente. */
public class ControlRemotoAvanzado extends ControlRemoto {

    public ControlRemotoAvanzado(String tipoProtocolo) {
        super(tipoProtocolo);
    }

    @Override
    public void encender(String destino) {
        protocolo.transmitir(destino, "ENCENDER");
    }

    @Override
    public void apagar(String destino) {
        protocolo.transmitir(destino, "APAGAR");
    }

    public void programarEncendido(String destino, String hora) {
        protocolo.transmitir(destino, "ENCENDER@" + hora);
    }

    public void modoEco(String destino) {
        protocolo.transmitir(destino, "MODO_ECO");
    }
}
