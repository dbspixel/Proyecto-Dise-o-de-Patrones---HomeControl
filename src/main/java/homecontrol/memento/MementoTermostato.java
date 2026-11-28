package homecontrol.memento;

/** Memento: instantanea inmutable del estado del termostato. */
public class MementoTermostato {
    private final double temperatura;

    public MementoTermostato(double temperatura) {
        this.temperatura = temperatura;
    }

    public double getTemperatura() {
        return temperatura;
    }
}
