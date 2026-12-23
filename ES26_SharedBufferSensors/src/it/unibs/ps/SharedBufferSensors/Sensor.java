package it.unibs.ps.SharedBufferSensors;
import java.util.Random;

public class Sensor extends Thread {

    private int identificativo;
    private SharedBuffer buffer;

    public Sensor(int identificativo, SharedBuffer buffer) {
        this.identificativo = identificativo;
        this.buffer = buffer;
    }

    public int getIdentificativo() {
        return this.identificativo;
    }

    @Override
    public void run() {

        try {

            Random generator = new Random();

            for (int i = 1; i <= 10; i++) {

                int valore = generator.nextInt(101);

                buffer.aggiungiValore(valore);

                System.out.println(
                    "Il sensore con identificativo: "
                    + this.getIdentificativo()
                    + ", ha aggiunto al buffer condiviso il valore "
                    + valore
                );

                Thread.sleep(1000);

            }

        } catch (InterruptedException e) {

            System.out.println(
                "Il thread è stato interrotto: " + e.getMessage()
            );

            Thread.currentThread().interrupt();

        }
    }
}
