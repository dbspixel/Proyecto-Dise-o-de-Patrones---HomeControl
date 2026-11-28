package homecontrol.decorator;

import homecontrol.abstracciones.Dispositivo;

/** Decorador concreto: acumula el consumo estimado de energia por uso. */
public class DecoradorConsumo extends DispositivoDecorador {

    private static final double WH_POR_USO = 0.5;
    private double consumoTotal = 0;

    private DecoradorConsumo(String nombreDispositivo) {
        super(nombreDispositivo);
    }

    public static Dispositivo sobre(String nombreDispositivo) {
        DecoradorConsumo d = new DecoradorConsumo(nombreDispositivo);
        d.registrarEnHub();
        return d;
    }

    @Override
    public void ejecutarAccion() {
        super.ejecutarAccion();
        consumoTotal += WH_POR_USO;
        System.out.println("[CONSUMO] " + getNombre() + " acumula " + consumoTotal + " Wh");
    }

    public double getConsumoTotal() {
        return consumoTotal;
    }
}
