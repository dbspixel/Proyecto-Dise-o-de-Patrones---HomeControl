package homecontrol.automatizacion;

import homecontrol.abstracciones.Dispositivo;
import homecontrol.fabrica.DispositivoFactory;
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

    /**
     * SRP / GRASP Experto en Informacion: el registro es responsabilidad del Hub,
     * pero la CREACION del dispositivo corresponde a la fabrica. El Hub delega la
     * creacion en DispositivoFactory y solo sabe mantener su inventario.
     */
    public Dispositivo registrarDispositivo(String tipo, String nombre, String ubicacion) {
        return agregarDispositivo(DispositivoFactory.crearDispositivo(tipo, nombre, ubicacion));
    }

    /** Agrega un dispositivo ya creado al inventario (baja visibilidad: lo usa el propio Hub). */
    private Dispositivo agregarDispositivo(Dispositivo d) {
        if (d != null) {
            dispositivos.add(d);
        }
        return d;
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

    /**
     * SRP: la ejecucion masiva de dispositivos es una operacion de automatizacion
     * (escenas), no de inventario. Vive en HomeControlFacade, que orquesta los
     * subsistemas; el Hub expone la informacion que posee (su lista).
     */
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
