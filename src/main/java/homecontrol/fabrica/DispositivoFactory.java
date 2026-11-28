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
            case "CERRADURA SEGURA":      
                return new CerraduraProxy(nombre, ubicacion);
            case "CERRADURA LEGACY":      
                return new CerraduraAdapter();
            case "TERMOSTATO LEGACY":     
                return new TermostatoAdapter();
            default:
                System.out.println("Tipo no valido");
                return null;
        }
    }
}
