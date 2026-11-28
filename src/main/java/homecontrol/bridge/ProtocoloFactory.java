package homecontrol.bridge;

/** Crea el implementor a partir de un texto, para que la abstraccion no reciba objetos de fuera. */
public class ProtocoloFactory {
    public static ProtocoloComunicacion crear(String tipo) {
        switch (tipo.toUpperCase()) {
            case "WIFI":
                return new ProtocoloWifi();
            case "ZIGBEE":
                return new ProtocoloZigbee();
            default:
                throw new IllegalArgumentException("Protocolo no soportado: " + tipo);
        }
    }
}
