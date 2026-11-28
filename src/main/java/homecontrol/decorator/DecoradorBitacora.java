package homecontrol.decorator;

import homecontrol.abstracciones.Dispositivo;

/** Decorador concreto: registra en consola cada accion del dispositivo. */
public class DecoradorBitacora extends DispositivoDecorador {

    private DecoradorBitacora(String nombreDispositivo) {
        super(nombreDispositivo);
    }

    public static Dispositivo sobre(String nombreDispositivo) {
        DecoradorBitacora d = new DecoradorBitacora(nombreDispositivo);
        d.registrarEnHub();
        return d;
    }

    @Override
    public void ejecutarAccion() {
        System.out.println("[BITACORA] Inicio de accion en " + getNombre());
        super.ejecutarAccion();
        System.out.println("[BITACORA] Fin de accion en " + getNombre());
    }
}
