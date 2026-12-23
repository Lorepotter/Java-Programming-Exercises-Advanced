package it.unibs.ps.SharedBufferSensors;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        SharedBuffer buffer = new SharedBuffer();
        Sensor s1 = new Sensor(1, buffer);
        Sensor s2 = new Sensor(2, buffer);
        Sensor s3 = new Sensor(3, buffer);
        Sensor s4 = new Sensor(4, buffer);
        Sensor s5 = new Sensor(5, buffer);

        // Avvio dei cinque thread
        s1.start();
        s2.start();
        s3.start();
        s4.start();
        s5.start();

        try {

            // Attesa della conclusione di tutti i thread
            s1.join();
            s2.join();
            s3.join();
            s4.join();
            s5.join();

        } catch (InterruptedException e) {

            System.out.println(
                "Il programma è stato interrotto: " + e.getMessage()
            );

            Thread.currentThread().interrupt();
            return;

        }

        // Lettura del buffer al termine dei thread
        List<Integer> lista = buffer.getBuffer();

        System.out.println(
            "Il buffer contiene: " + lista.size() + " valori al momento."
        );

        System.out.println("Contenuto del buffer: " + lista);

    }
}
