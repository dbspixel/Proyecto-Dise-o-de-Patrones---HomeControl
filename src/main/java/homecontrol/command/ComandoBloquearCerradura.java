package homecontrol.command;

import homecontrol.abstracciones.IBloqueable;

public class ComandoBloquearCerradura extends ComandoBase {
    public ComandoBloquearCerradura(String nombreDispositivo) {
        super(nombreDispositivo);
    }

    @Override
    public void ejecutar() {
        receptor(IBloqueable.class).bloquear();
    }

    @Override
    public void deshacer() {
        receptor(IBloqueable.class).desbloquear();
    }
}
