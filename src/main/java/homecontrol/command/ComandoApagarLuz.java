package homecontrol.command;

import homecontrol.dispositivos.LuzIntenligente;

public class ComandoApagarLuz extends ComandoBase {
    public ComandoApagarLuz(String nombreDispositivo) {
        super(nombreDispositivo);
    }

    @Override
    public void ejecutar() {
        ((LuzIntenligente) receptor()).apagar();
    }

    @Override
    public void deshacer() {
        ((LuzIntenligente) receptor()).encender();
    }
}
