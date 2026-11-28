package homecontrol.command;

import homecontrol.abstracciones.IEncendible;

public class ComandoEncenderLuz extends ComandoBase {
    public ComandoEncenderLuz(String nombreDispositivo) {
        super(nombreDispositivo);
    }

    @Override
    public void ejecutar() {
        receptor(IEncendible.class).encender();
    }

    @Override
    public void deshacer() {
        receptor(IEncendible.class).apagar();
    }
}
