package homecontrol.command;

import homecontrol.dispositivos.LuzIntenligente;

public class ComandoEncenderLuz extends ComandoBase {
    public ComandoEncenderLuz(String nombreDispositivo) {
        super(nombreDispositivo);
    }

    @Override
    public void ejecutar() {
        ((LuzIntenligente) receptor()).encender();
    }

    @Override
    public void deshacer() {
        ((LuzIntenligente) receptor()).apagar();
    }
}
