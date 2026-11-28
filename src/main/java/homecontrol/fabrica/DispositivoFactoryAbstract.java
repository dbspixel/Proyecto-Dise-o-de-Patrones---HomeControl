package homecontrol.fabrica;

import homecontrol.abstracciones.Dispositivo;


public interface DispositivoFactoryAbstract {

    Dispositivo crearLuz(String nombre, String ubicacion);

    Dispositivo crearCerradura(String nombre, String ubicacion);

    Dispositivo crearTermostato(String nombre, String ubicacion);
}
