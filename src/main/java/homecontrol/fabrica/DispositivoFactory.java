package homecontrol.fabrica;

import homecontrol.abstracciones.Dispositivo;
import homecontrol.adapters.CerraduraAdapter;
import homecontrol.adapters.TermostatoAdapter;
import homecontrol.dispositivos.*;
import homecontrol.proxy.CerraduraProxy;

public class DispositivoFactory {
    public static Dispositivo crearDispositivo(String tipo, String nombre, String ubicacion) {
        switch (tipo.toUpperCase()) {
            case "LUZ":
                return new LuzIntenligente(nombre, ubicacion);
            case "CERRADURA":
                return new CerraduraInteligente(nombre, ubicacion);
            case "TERMOSTATO":
                return new Termostato(nombre, ubicacion);
            case "CERRADURA_SEGURA":      // Proxy de proteccion
                return new CerraduraProxy(nombre, ubicacion);
            case "CERRADURA_LEGACY":      // Adapter
                return new CerraduraAdapter();
            case "TERMOSTATO_LEGACY":     // Adapter
                return new TermostatoAdapter();
            default:
                System.out.println("Tipo no valido");
                return null;
        }
    }
}
