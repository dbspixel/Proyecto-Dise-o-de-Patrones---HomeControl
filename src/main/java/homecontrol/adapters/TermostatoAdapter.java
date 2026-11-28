package homecontrol.adapters;

import homecontrol.abstracciones.Dispositivo;
import homecontrol.legacy.TermostatoLegacy;

/** Adapter de objeto: traduce leerFahrenheit() a medir() en Celsius. */
public class TermostatoAdapter extends Dispositivo {

    private TermostatoLegacy termostatoViejo = new TermostatoLegacy();

    public TermostatoAdapter() {
        super("Termostato Viejo", "Sotano");
    }

    public double medir() {
        double fahrenheit = termostatoViejo.leerFahrenheit();
        return Math.round((fahrenheit - 32) * 5.0 / 9.0 * 10.0) / 10.0;
    }

    @Override
    public void ejecutarAccion() {
        System.out.println(getNombre() + " (adaptado) midiendo: " + medir() + "°C");
    }
}
