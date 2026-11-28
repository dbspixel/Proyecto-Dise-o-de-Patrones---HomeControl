package homecontrol.dispositivos;

import homecontrol.abstracciones.Dispositivo;
import homecontrol.abstracciones.IMedible;
import homecontrol.memento.MementoTermostato;

/** Originator del patron Memento: crea y restaura sus propias instantaneas. */
public class Termostato extends Dispositivo implements IMedible {

    private double temperatura = 24.0;

    public Termostato(String nombre, String ubicacion) {
        super(nombre, ubicacion);
    }

    @Override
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
