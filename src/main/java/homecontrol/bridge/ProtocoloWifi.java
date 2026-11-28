package homecontrol.bridge;

public class ProtocoloWifi implements ProtocoloComunicacion {
    @Override
    public void transmitir(String destino, String orden) {
        System.out.println("[WIFI] -> " + destino + ": " + orden);
    }

    @Override
    public String getNombre() {
        return "WIFI";
    }
}
