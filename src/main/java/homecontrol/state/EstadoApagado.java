package homecontrol.state;

public class EstadoApagado implements IEstado {

    @Override
    public void manejarSolicitud() {
        System.out.println("La luz esta apagada. Encendiendo sistema");
    }

    @Override
    public IEstado siguiente() {
        return new EstadoEncendido();
    }

    @Override
    public String getNombre() {
        return "APAGADO";
    }
}
