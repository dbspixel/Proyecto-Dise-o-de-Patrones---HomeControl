package homecontrol.abstracciones;

/**
 * Clase abstracta base de todos los dispositivos.
 * Actua como "Component" del patron Composite: las hojas (luz, cerradura...)
 * usan el mostrar() por defecto y los grupos lo sobrescriben.
 */
public abstract class Dispositivo {
    String nombre;
    String ubicacion;

    public Dispositivo(String nombre, String ubicacion) {
        this.nombre = nombre;
        this.ubicacion = ubicacion;
    }

    public abstract void ejecutarAccion();

    public String getNombre() {
        return nombre;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    /** Muestra el dispositivo con sangria (Composite: comportamiento de hoja). */
    public void mostrar(String sangria) {
        System.out.println(sangria + "- " + getNombre() + " (" + getUbicacion() + ")");
    }
}
