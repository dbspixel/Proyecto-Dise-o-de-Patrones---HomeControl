package homecontrol.memento;

import java.util.ArrayDeque;
import java.util.Deque;

/** Caretaker: guarda los mementos sin conocer su contenido. */
public class HistorialTermostato {
    private final Deque<MementoTermostato> pila = new ArrayDeque<>();

    public void guardar(MementoTermostato memento) {
        pila.push(memento);
    }

    /** Devuelve la ultima instantanea guardada o null si no hay. */
    public MementoTermostato deshacer() {
        return pila.isEmpty() ? null : pila.pop();
    }

    public int cantidad() {
        return pila.size();
    }
}
