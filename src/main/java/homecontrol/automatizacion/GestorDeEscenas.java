package homecontrol.automatizacion;

public class GestorDeEscenas {
    private HubCentral hub = HubCentral.getInstancia();

    public void modoNoche() {
        System.out.println("Activando modo noche.");
        hub.ejecutarTodo();
    }

    public void modoDia() {
        System.out.println("Activando modo dia.");
        hub.ejecutarTodo();
    }
}
