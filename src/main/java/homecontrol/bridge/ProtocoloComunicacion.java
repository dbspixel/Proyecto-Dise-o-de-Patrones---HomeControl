package homecontrol.bridge;

/** Implementor del Bridge: como viaja la orden hasta el dispositivo. */
public interface ProtocoloComunicacion {
    void transmitir(String destino, String orden);
    String getNombre();
}
