package homecontrol.command;

import homecontrol.abstracciones.IBloqueable;

public class ComandoDesbloquearCerradura extends ComandoBase {
    public ComandoDesbloquearCerradura(String nombreDispositivo) {
        super(nombreDispositivo);
    }

    @Override
    public void ejecutar() {
        receptor(IBloqueable.class).desbloquear();
    }

    @Override
    public void deshacer() {
        receptor(IBloqueable.class).bloquear();
    }
}
