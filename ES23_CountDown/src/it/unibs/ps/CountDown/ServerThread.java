package it.unibs.ps.CountDown;
import java.io.IOException;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

public class ServerThread extends Thread {

    private Socket s;

    public ServerThread(Socket s) {
        this.s = s;
    }

    @Override
    public void run() {

        try {

            // Stream di input e output
            Scanner scan = new Scanner(s.getInputStream());

            PrintWriter output = new PrintWriter(
                s.getOutputStream(), true
            );

            // Lettura del numero inviato dal client
            String data = scan.nextLine();

            int number = Integer.parseInt(data);

            // Conto alla rovescia
            for (int i = number; i >= 0; i--) {

                output.println(i);

                Thread.sleep(1000);

            }

            // Chiusura degli stream
            scan.close();
            output.close();

        } catch (IOException e) {

            System.out.println(
                "Errore di comunicazione: " + e.getMessage()
            );

        } catch (InterruptedException e) {

            System.out.println(
                "Thread interrotto: " + e.getMessage()
            );

            Thread.currentThread().interrupt();

        } catch (NumberFormatException e) {

            System.out.println(
                "Il valore ricevuto non è un numero valido."
            );

        } finally {

            try {
                if (s != null && !s.isClosed()) {
                    s.close();
                }
            } catch (IOException e) {
                System.out.println(
                    "Errore durante la chiusura del socket: "
                    + e.getMessage()
                );
            }

        }
    }
}
