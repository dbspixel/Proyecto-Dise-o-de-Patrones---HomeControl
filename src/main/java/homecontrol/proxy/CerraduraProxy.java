package homecontrol.proxy;

import homecontrol.abstracciones.Dispositivo;
import homecontrol.abstracciones.IBloqueable;
import homecontrol.dispositivos.CerraduraInteligente;

/**
 * Proxy de proteccion + carga diferida de una cerradura.
 * Crea la cerradura real solo cuando hace falta y exige PIN para desbloquear.
 */
public class CerraduraProxy extends Dispositivo implements IBloqueable {

    private static final String PIN = "1234";
    private static final int MAX_INTENTOS = 3;

    private CerraduraInteligente real;      // creada bajo demanda
    private boolean autenticado = false;
    private int intentosFallidos = 0;

    public CerraduraProxy(String nombre, String ubicacion) {
        super(nombre, ubicacion);
    }

    private CerraduraInteligente real() {
        if (real == null) {
            System.out.println("[PROXY] Creando cerradura real de " + getNombre());
            real = new CerraduraInteligente(getNombre(), getUbicacion());
        }
        return real;
    }

    public boolean autenticar(String pin) {
        if (intentosFallidos >= MAX_INTENTOS) {
            System.out.println("[PROXY] Cerradura bloqueada por intentos fallidos.");
            return false;
        }
        if (PIN.equals(pin)) {
            autenticado = true;
            intentosFallidos = 0;
            System.out.println("[PROXY] PIN correcto.");
        } else {
            intentosFallidos++;
            System.out.println("[PROXY] PIN incorrecto (" + intentosFallidos + "/" + MAX_INTENTOS + ").");
        }
        return autenticado;
    }

    public void cerrarSesion() {
        autenticado = false;
    }

    @Override
    public void ejecutarAccion() {
        bloquear();
    }

    @Override
    public void bloquear() {
        real().bloquear();   // bloquear siempre esta permitido
    }

    @Override
    public void desbloquear() {
        if (!autenticado) {
            System.out.println("[PROXY] Acceso denegado: " + getNombre() + " requiere autenticacion.");
            return;
        }
        real().desbloquear();
    }
}
