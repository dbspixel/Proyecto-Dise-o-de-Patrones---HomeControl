package homecontrol.bridge;

public class ProtocoloZigbee implements ProtocoloComunicacion {
    @Override
    public void transmitir(String destino, String orden) {
        System.out.println("[ZIGBEE] -> " + destino + ": " + orden);
    }

    @Override
    public String getNombre() {
        return "ZIGBEE";
    }
}
