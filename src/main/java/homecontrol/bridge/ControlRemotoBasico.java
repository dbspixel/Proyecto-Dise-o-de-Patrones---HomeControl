package homecontrol.bridge;

/** Abstraccion refinada: solo encender y apagar. */
public class ControlRemotoBasico extends ControlRemoto {

    public ControlRemotoBasico(String tipoProtocolo) {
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
}
