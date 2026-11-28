package homecontrol.memento;

import java.util.ArrayDeque;
import java.util.Deque;

public class HistorialTermostato {
    private final Deque<MementoTermostato> pila = new ArrayDeque<>();

    public void guardar(MementoTermostato memento) {
        pila.push(memento);
    }

    public MementoTermostato deshacer() {
        return pila.isEmpty() ? null : pila.pop();
    }
}
