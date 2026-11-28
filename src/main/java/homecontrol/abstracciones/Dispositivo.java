package homecontrol.abstracciones;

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

    public void mostrar(String sangria) {
        System.out.println(sangria + "- " + getNombre() + " (" + getUbicacion() + ")");
    }
}
