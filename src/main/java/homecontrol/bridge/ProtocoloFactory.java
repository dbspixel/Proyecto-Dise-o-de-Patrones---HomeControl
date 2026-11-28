package homecontrol.bridge;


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
