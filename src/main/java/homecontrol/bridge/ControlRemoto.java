package homecontrol.bridge;


public abstract class ControlRemoto {

    protected ProtocoloComunicacion protocolo;

    protected ControlRemoto(String tipoProtocolo) {
        this.protocolo = ProtocoloFactory.crear(tipoProtocolo);
    }


    public void cambiarProtocolo(String tipoProtocolo) {
        this.protocolo = ProtocoloFactory.crear(tipoProtocolo);
        System.out.println("Protocolo cambiado a " + protocolo.getNombre());
    }

    public abstract void encender(String destino);
    public abstract void apagar(String destino);
}
