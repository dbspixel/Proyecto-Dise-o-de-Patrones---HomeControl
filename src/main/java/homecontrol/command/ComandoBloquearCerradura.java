package homecontrol.command;

import homecontrol.proxy.CerraduraProxy;

public class ComandoBloquearCerradura extends ComandoBase {
    public ComandoBloquearCerradura(String nombreDispositivo) {
        super(nombreDispositivo);
    }

    @Override
    public void ejecutar() {
        ((CerraduraProxy) receptor()).bloquear();
    }

    @Override
    public void deshacer() {
        ((CerraduraProxy) receptor()).desbloquear();
    }
}
