package homecontrol.bridge;


public interface ProtocoloComunicacion {
    void transmitir(String destino, String orden);
    String getNombre();
}
