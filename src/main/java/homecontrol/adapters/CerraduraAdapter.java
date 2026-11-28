package homecontrol.adapters;

import homecontrol.abstracciones.Dispositivo;
import homecontrol.legacy.CerraduraViejaLegacy;

/** Adapter de objeto: traduce girarLlave() del equipo legacy a bloquear()/desbloquear(). */
public class CerraduraAdapter extends Dispositivo {

    private final CerraduraViejaLegacy cerraduraVieja = new CerraduraViejaLegacy();

    public CerraduraAdapter() {
        super("Cerradura Vieja", "Entrada Principal ");
    }

    @Override
    public void ejecutarAccion() {
        bloquear();
    }

    public void bloquear() {
        cerraduraVieja.girarLlave();
        System.out.println("Cerradura bloqueada ");
    }

    public void desbloquear() {
        cerraduraVieja.girarLlave();
        System.out.println("Cerradura desbloqueada ");
    }
}
