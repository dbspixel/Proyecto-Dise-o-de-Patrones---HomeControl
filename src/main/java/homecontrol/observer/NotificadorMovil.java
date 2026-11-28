package homecontrol.observer;

/** Nuevo observador: envia una notificacion push ante cualquier evento. */
public class NotificadorMovil implements Observador {

    private String usuario;

    public NotificadorMovil(String usuario) {
        this.usuario = usuario;
    }

    @Override
    public void actualizar(String mensaje) {
        System.out.println("[PUSH a " + usuario + "] " + mensaje);
    }
}
