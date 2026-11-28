package homecontrol.facade;

import homecontrol.abstracciones.Dispositivo;
import homecontrol.automatizacion.Escena;
import homecontrol.automatizacion.HubCentral;
import homecontrol.command.ComandoAjustarTemperatura;
import homecontrol.command.ComandoApagarLuz;
import homecontrol.command.ComandoBloquearCerradura;
import homecontrol.command.ComandoDesbloquearCerradura;
import homecontrol.command.ComandoEncenderLuz;
import homecontrol.command.ControlComandos;
import homecontrol.fabrica.DispositivoFactory;

/**
 * Facade: interfaz unica y simple sobre varios subsistemas
 * (fabrica, hub, escenas con Builder y comandos con deshacer).
 * Todos sus colaboradores los crea o los obtiene ella misma (sin inyeccion).
 */
public class HomeControlFacade {

    public static final String LUZ = "Luz Sala";
    public static final String CERRADURA = "Cerradura Puerta";
    public static final String TERMOSTATO = "Termostato Principal";

    private final HubCentral hub = HubCentral.getInstancia();
    private final ControlComandos control = new ControlComandos();

    /** Crea un dispositivo con la fabrica y lo registra en el hub en un solo paso. */
    public Dispositivo registrarDispositivo(String tipo, String nombre, String ubicacion) {
        Dispositivo d = DispositivoFactory.crearDispositivo(tipo, nombre, ubicacion);
        if (d != null) {
            hub.agregarDispositivo(d);
        }
        return d;
    }

    public void modoNoche() {
        Escena noche = new Escena.Builder("Noche")
                .conIntensidadLuces(0)
                .conTemperatura(18.0)
                .construir();
        System.out.println("[FACADE] Activando " + noche);
        control.ejecutar(new ComandoApagarLuz(LUZ));
        control.ejecutar(new ComandoBloquearCerradura(CERRADURA));
        control.ejecutar(new ComandoAjustarTemperatura(TERMOSTATO, noche.getTemperaturaObjetivo()));
    }

    public void modoDia() {
        Escena dia = new Escena.Builder("Dia")
                .conIntensidadLuces(80)
                .conTemperatura(23.0)
                .construir();
        System.out.println("[FACADE] Activando " + dia);
        control.ejecutar(new ComandoEncenderLuz(LUZ));
        control.ejecutar(new ComandoDesbloquearCerradura(CERRADURA));
        control.ejecutar(new ComandoAjustarTemperatura(TERMOSTATO, dia.getTemperaturaObjetivo()));
    }

    /** Revierte los ultimos 3 cambios (una escena completa). */
    public void revertirEscena() {
        System.out.println("[FACADE] Revirtiendo la ultima escena");
        control.deshacer(3);
    }

    public void mostrarEstado() {
        hub.mostrarDispositivos();
    }
}
