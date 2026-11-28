package homecontrol.composite;

import homecontrol.abstracciones.Dispositivo;
import java.util.ArrayList;
import java.util.List;

/**
 * Composite: un grupo (habitacion, piso...) que es a la vez un Dispositivo.
 * Puede contener hojas u otros grupos y se ejecuta de forma uniforme.
 */
public class GrupoDispositivos extends Dispositivo {

    private List<Dispositivo> hijos = new ArrayList<>();

    public GrupoDispositivos(String nombre, String ubicacion) {
        super(nombre, ubicacion);
    }

    public void agregar(Dispositivo d) {
        hijos.add(d);
    }

    public void quitar(Dispositivo d) {
        hijos.remove(d);
    }

    @Override
    public void ejecutarAccion() {
        System.out.println("Ejecutando grupo " + getNombre() + ":");
        for (Dispositivo d : hijos) {
            d.ejecutarAccion();
        }
    }

    @Override
    public void mostrar(String sangria) {
        System.out.println(sangria + "+ Grupo " + getNombre() + " (" + getUbicacion() + ")");
        for (Dispositivo d : hijos) {
            d.mostrar(sangria + "    ");
        }
    }
}
