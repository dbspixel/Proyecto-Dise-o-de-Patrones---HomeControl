package homecontrol.command;

import homecontrol.abstracciones.IEncendible;

public class ComandoApagarLuz extends ComandoBase {
    public ComandoApagarLuz(String nombreDispositivo) {
        super(nombreDispositivo);
    }

    @Override
    public void ejecutar() {
        receptor(IEncendible.class).apagar();
    }

    @Override
    public void deshacer() {
        receptor(IEncendible.class).encender();
    }
}
