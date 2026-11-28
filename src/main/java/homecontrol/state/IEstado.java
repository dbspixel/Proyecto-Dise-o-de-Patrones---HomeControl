package homecontrol.state;

public interface IEstado {
    void manejarSolicitud();
    IEstado siguiente();
    String getNombre();
}
