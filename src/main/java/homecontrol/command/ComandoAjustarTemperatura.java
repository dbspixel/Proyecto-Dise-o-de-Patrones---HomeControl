package homecontrol.command;

import homecontrol.dispositivos.Termostato;
import homecontrol.memento.MementoTermostato;

/** Comando que usa Memento para poder deshacer el cambio de temperatura. */
public class ComandoAjustarTemperatura extends ComandoBase {

    private final double nuevaTemperatura;
    private MementoTermostato anterior;

    public ComandoAjustarTemperatura(String nombreDispositivo, double nuevaTemperatura) {
        super(nombreDispositivo);
        this.nuevaTemperatura = nuevaTemperatura;
    }

    @Override
    public void ejecutar() {
        Termostato t = receptor(Termostato.class);
        anterior = t.crearMemento();
        t.setTemperatura(nuevaTemperatura);
        System.out.println(t.getNombre() + " ajustado a " + nuevaTemperatura + "°C");
    }

    @Override
    public void deshacer() {
        if (anterior == null) {
            return;
        }
        Termostato t = receptor(Termostato.class);
        t.restaurar(anterior);
        System.out.println(t.getNombre() + " restaurado a " + t.medir() + "°C");
    }
}
