package homecontrol.state;

public class EstadoEncendido implements IEstado {

    @Override
    public void manejarSolicitud() {
        System.out.println("La luz esta encendida. Apagando sistema.");
    }

    @Override
    public IEstado siguiente() {
        return new EstadoApagado();
    }

    @Override
    public String getNombre() {
        return "ENCENDIDO";
    }
}
