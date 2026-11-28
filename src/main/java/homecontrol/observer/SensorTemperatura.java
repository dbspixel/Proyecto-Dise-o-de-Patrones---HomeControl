package homecontrol.observer;

import java.util.ArrayList;
import java.util.List;

/** Segundo Sujeto: avisa a sus observadores cuando la temperatura supera el umbral. */
public class SensorTemperatura implements Sujeto {

    private static final double UMBRAL = 30.0;
    private List<Observador> observadores = new ArrayList<>();

    @Override
    public void agregarObservador(Observador o) {
        observadores.add(o);
    }

    @Override
    public void quitarObservador(Observador o) {
        observadores.remove(o);
    }

    @Override
    public void notificar(String mensaje) {
        for (Observador o : observadores) {
            o.actualizar(mensaje);
        }
    }

    public void registrarTemperatura(double grados) {
        System.out.println("Sensor de temperatura leyo " + grados + "°C");
        if (grados > UMBRAL) {
            notificar("Temperatura alta: " + grados + "°C");
        }
    }
}
