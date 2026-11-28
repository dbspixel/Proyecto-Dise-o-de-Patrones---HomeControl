package homecontrol.command;

import java.util.ArrayDeque;
import java.util.Deque;

/** Invoker: ejecuta comandos sin conocer a los receptores y guarda el historial para deshacer. */
public class ControlComandos {

    private final Deque<Comando> historial = new ArrayDeque<>();

    public void ejecutar(Comando comando) {
        comando.ejecutar();
        historial.push(comando);
    }

    public void deshacerUltimo() {
        if (historial.isEmpty()) {
            System.out.println("No hay comandos para deshacer.");
            return;
        }
        historial.pop().deshacer();
    }

    public void deshacer(int cantidad) {
        for (int i = 0; i < cantidad; i++) {
            deshacerUltimo();
        }
    }

    public int pendientes() {
        return historial.size();
    }
}
