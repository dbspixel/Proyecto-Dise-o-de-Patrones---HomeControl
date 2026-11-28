package homecontrol.bridge;

/**
 * Abstraccion del Bridge. El "puente" es el atributo protocolo: la abstraccion
 * (tipo de control) y la implementacion (protocolo) varian por separado.
 * El protocolo se crea internamente a partir de un texto (sin inyeccion).
 */
public abstract class ControlRemoto {

    protected ProtocoloComunicacion protocolo;

    protected ControlRemoto(String tipoProtocolo) {
        this.protocolo = ProtocoloFactory.crear(tipoProtocolo);
    }

    /** Cambia el protocolo en tiempo de ejecucion. */
    public void cambiarProtocolo(String tipoProtocolo) {
        this.protocolo = ProtocoloFactory.crear(tipoProtocolo);
        System.out.println("Protocolo cambiado a " + protocolo.getNombre());
    }

    public abstract void encender(String destino);
    public abstract void apagar(String destino);
}
