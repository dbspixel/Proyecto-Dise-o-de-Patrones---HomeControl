package homecontrol.automatizacion;

import homecontrol.abstracciones.Dispositivo;
import java.util.ArrayList;
import java.util.List;

public class HubCentral {
    private static HubCentral instancia;
    private List<Dispositivo> dispositivos = new ArrayList<>();

    //Singleton
    private HubCentral() {}

    public static HubCentral getInstancia() {
        if (instancia == null) {
            instancia = new HubCentral();
        }
        return instancia;
    }

    public void agregarDispositivo(Dispositivo d) {
        dispositivos.add(d);
    }

    /** Busca un dispositivo registrado por su nombre (null si no existe). */
    public Dispositivo buscarPorNombre(String nombre) {
        for (Dispositivo d : dispositivos) {
            if (d.getNombre().equals(nombre)) {
                return d;
            }
        }
        return null;
    }

    /** Sustituye el dispositivo registrado con ese nombre (usado por los decoradores). */
    public void reemplazarDispositivo(String nombre, Dispositivo nuevo) {
        for (int i = 0; i < dispositivos.size(); i++) {
            if (dispositivos.get(i).getNombre().equals(nombre)) {
                dispositivos.set(i, nuevo);
                return;
            }
        }
    }

    public void ejecutarTodo() {
        System.out.println("--Hub central ejecutando todo--");
        for (Dispositivo d : dispositivos) {
            d.ejecutarAccion();
        }
    }

    public void mostrarDispositivos() {
        System.out.println("--Dispositivos registrados en el hub--");
        for (Dispositivo d : dispositivos) {
            d.mostrar("");
        }
    }
}
