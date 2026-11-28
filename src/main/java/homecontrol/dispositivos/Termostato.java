package homecontrol.dispositivos;

import homecontrol.abstracciones.Dispositivo;
import homecontrol.memento.MementoTermostato;

/** Originator del patron Memento: crea y restaura sus propias instantaneas. */
public class Termostato extends Dispositivo {

    private double temperatura = 24.0;

    public Termostato(String nombre, String ubicacion) {
        super(nombre, ubicacion);
    }

    public double medir() {
        return temperatura;
    }

    public void setTemperatura(double temperatura) {
        this.temperatura = temperatura;
    }

    @Override
    public void ejecutarAccion() {
        System.out.println(getNombre() + " midiendo: " + medir() + "°C");
    }

    public MementoTermostato crearMemento() {
        return new MementoTermostato(temperatura);
    }

    public void restaurar(MementoTermostato memento) {
        this.temperatura = memento.getTemperatura();
    }
}
