package homecontrol.automatizacion;

import homecontrol.abstracciones.Dispositivo;
import homecontrol.fabrica.DispositivoFactory;
import java.util.ArrayList;
import java.util.List;

public class HubCentral {
    private static HubCentral instancia;
    private List<Dispositivo> dispositivos = new ArrayList<>();

    private HubCentral() {}

    public static HubCentral getInstancia() {
        if (instancia == null) {
            instancia = new HubCentral();
        }
        return instancia;
    }

    public Dispositivo registrarDispositivo(String tipo, String nombre, String ubicacion) {
        return agregarDispositivo(DispositivoFactory.crearDispositivo(tipo, nombre, ubicacion));
    }

    private Dispositivo agregarDispositivo(Dispositivo d) {
        if (d != null) {
            dispositivos.add(d);
        }
        return d;
    }

    public Dispositivo buscarPorNombre(String nombre) {
        for (Dispositivo d : dispositivos) {
            if (d.getNombre().equals(nombre)) {
                return d;
            }
        }
        return null;
    }

    public void reemplazarDispositivo(String nombre, Dispositivo nuevo) {
        for (int i = 0; i < dispositivos.size(); i++) {
            if (dispositivos.get(i).getNombre().equals(nombre)) {
                dispositivos.set(i, nuevo);
                return;
            }
        }
    }

    public List<Dispositivo> getDispositivos() {
        return new ArrayList<>(dispositivos);
    }

    public void mostrarDispositivos() {
        System.out.println("--Dispositivos registrados en el hub--");
        for (Dispositivo d : dispositivos) {
            d.mostrar("");
        }
    }
}
