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


public class HomeControlFacade {

    public static final String LUZ = "Luz Sala";
    public static final String CERRADURA = "Cerradura Puerta";
    public static final String TERMOSTATO = "Termostato Principal";

    private final HubCentral hub = HubCentral.getInstancia();
    private final ControlComandos control = new ControlComandos();

    
    public Dispositivo registrarDispositivo(String tipo, String nombre, String ubicacion) {
        return hub.registrarDispositivo(tipo, nombre, ubicacion);
    }

    
    public void ejecutarTodosLosDispositivos() {
        System.out.println("--Ejecutando todos los dispositivos--");
        for (Dispositivo d : hub.getDispositivos()) {
            d.ejecutarAccion();
        }
    }

    public void modoNoche() {
        Escena noche = new Escena.Builder("Noche")
                .conIntensidadLuces(0)
                .conTemperatura(18.0)
                .construir();
        System.out.println(" Activando " + noche);
        control.ejecutar(new ComandoApagarLuz(LUZ));
        control.ejecutar(new ComandoBloquearCerradura(CERRADURA));
        control.ejecutar(new ComandoAjustarTemperatura(TERMOSTATO, noche.getTemperaturaObjetivo()));
    }

    public void modoDia() {
        Escena dia = new Escena.Builder("Dia")
                .conIntensidadLuces(80)
                .conTemperatura(23.0)
                .construir();
        System.out.println(" Activando " + dia);
        control.ejecutar(new ComandoEncenderLuz(LUZ));
        control.ejecutar(new ComandoDesbloquearCerradura(CERRADURA));
        control.ejecutar(new ComandoAjustarTemperatura(TERMOSTATO, dia.getTemperaturaObjetivo()));
    }

    
    public void revertirEscena() {
        System.out.println("Revirtiendo la ultima escena");
        control.deshacer(3);
    }

    public void mostrarEstado() {
        hub.mostrarDispositivos();
    }
}
