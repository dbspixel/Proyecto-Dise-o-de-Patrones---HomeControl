package homecontrol.fabrica;

import homecontrol.abstracciones.Dispositivo;
import homecontrol.dispositivos.CerraduraInteligente;
import homecontrol.dispositivos.LuzIntenligente;
import homecontrol.dispositivos.Termostato;


public class FabricaDispositivosInteligentes implements DispositivoFactoryAbstract {

    @Override
    public Dispositivo crearLuz(String nombre, String ubicacion) {
        return new LuzIntenligente(nombre, ubicacion);
    }

    @Override
    public Dispositivo crearCerradura(String nombre, String ubicacion) {
        return new CerraduraInteligente(nombre, ubicacion);
    }

    @Override
    public Dispositivo crearTermostato(String nombre, String ubicacion) {
        return new Termostato(nombre, ubicacion);
    }
}
