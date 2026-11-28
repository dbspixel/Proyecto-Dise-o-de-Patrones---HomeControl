package homecontrol.command;

/** Command: encapsula una solicitud como objeto, con opcion de deshacer. */
public interface Comando {
    void ejecutar();
    void deshacer();
}
