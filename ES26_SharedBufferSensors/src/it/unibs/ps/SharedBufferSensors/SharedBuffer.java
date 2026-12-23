package it.unibs.ps.SharedBufferSensors;
import java.util.*;

public class SharedBuffer{

    private List<Integer> buffer;

    public SharedBuffer() {
        this.buffer = new ArrayList<>();
    }

    public synchronized List<Integer> getBuffer() {
        return new ArrayList<>(this.buffer);
    }

    public synchronized void aggiungiValore(int elemento) {
        buffer.add(elemento);
    }
}
