package homecontrol.fabrica;

import homecontrol.abstracciones.Dispositivo;
import homecontrol.adapters.CerraduraAdapter;
import homecontrol.adapters.TermostatoAdapter;
import homecontrol.dispositivos.LuzIntenligente;

/**
 * Fabrica concreta 2 del patron Abstract Factory: familia de equipos legacy.
 * Reutiliza los Adapter existentes (CerraduraAdapter / TermostatoAdapter) para
 * que el equipo viejo encaje en la interfaz comun Dispositivo. La luz no tiene
 * version legacy, asi que se devuelve una LuzIntenligente normal.
 */
public class FabricaDispositivosLegacy implements DispositivoFactoryAbstract {

    @Override
    public Dispositivo crearLuz(String nombre, String ubicacion) {
        // No existe variante legacy de luz: se reutiliza la inteligente.
        return new LuzIntenligente(nombre, ubicacion);
    }

    @Override
    public Dispositivo crearCerradura(String nombre, String ubicacion) {
        return new CerraduraAdapter();
    }

    @Override
    public Dispositivo crearTermostato(String nombre, String ubicacion) {
        return new TermostatoAdapter();
    }
}
