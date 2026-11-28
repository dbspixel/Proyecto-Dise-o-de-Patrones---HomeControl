package homecontrol.observer;

import homecontrol.dispositivos.LuzIntenligente;


public class LuzAutomatica implements Observador {

    private final String nombre;
    private final LuzIntenligente luz;

    public LuzAutomatica(String nombre) {
        this.nombre = nombre;
        this.luz = new LuzIntenligente(nombre, "Pasillo");
    }

    @Override
    public void actualizar(String mensaje) {
        System.out.println(nombre + " se encendio automaticamente por: " + mensaje);
        luz.encender();
    }
}
