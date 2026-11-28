package homecontrol.state;

/**
 * Patron State: cada estado concreto define su comportamiento y
 * sabe cual es el estado que le sigue (sin recibir el contexto).
 */
public interface IEstado {
    void manejarSolicitud();
    IEstado siguiente();
    String getNombre();
}
