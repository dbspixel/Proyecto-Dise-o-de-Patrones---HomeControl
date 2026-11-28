package homecontrol.fabrica;

import homecontrol.abstracciones.Dispositivo;
import homecontrol.adapters.CerraduraAdapter;
import homecontrol.adapters.TermostatoAdapter;
import homecontrol.dispositivos.LuzIntenligente;


public class FabricaDispositivosLegacy implements DispositivoFactoryAbstract {

    @Override
    public Dispositivo crearLuz(String nombre, String ubicacion) {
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
