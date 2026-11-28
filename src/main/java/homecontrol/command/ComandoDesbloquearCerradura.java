package homecontrol.command;

import homecontrol.proxy.CerraduraProxy;

public class ComandoDesbloquearCerradura extends ComandoBase {
    public ComandoDesbloquearCerradura(String nombreDispositivo) {
        super(nombreDispositivo);
    }

    @Override
    public void ejecutar() {
        ((CerraduraProxy) receptor()).desbloquear();
    }

    @Override
    public void deshacer() {
        ((CerraduraProxy) receptor()).bloquear();
    }
}
