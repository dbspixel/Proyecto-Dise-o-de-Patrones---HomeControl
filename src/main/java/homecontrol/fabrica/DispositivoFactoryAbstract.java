package homecontrol.fabrica;

import homecontrol.abstracciones.Dispositivo;

/**
 * Interfaz del patron Abstract Factory: define una "familia" de productos
 * relacionados (luz, cerradura, termostato) sin exponer las clases concretas
 * al cliente. Cada fabrica concreta (Inteligentes / Legacy) decide QUÉ
 * variantes de la familia se construyen.
 */
public interface DispositivoFactoryAbstract {

    Dispositivo crearLuz(String nombre, String ubicacion);

    Dispositivo crearCerradura(String nombre, String ubicacion);

    Dispositivo crearTermostato(String nombre, String ubicacion);
}
