package it.unibs.ps.CountDown;
import java.io.IOException;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

public class SimpleClient {

    private int port = 5000;

    private Socket s = null;

    public void go() {

        try {

            // Connessione al server locale
            s = new Socket("localhost", port);

            // Stream di input e output
            Scanner input = new Scanner(s.getInputStream());

            PrintWriter output = new PrintWriter(
                s.getOutputStream(), true
            );

            // Invio del numero iniziale
            int number = 100;

            output.println(number);

            // Ricezione e visualizzazione del conto alla rovescia
            while (input.hasNextLine()) {

                System.out.println(input.nextLine());

            }

            // Chiusura degli stream
            input.close();
            output.close();

            // Chiusura del socket
            s.close();

        } catch (IOException e) {

            System.out.println(
                "Errore durante la comunicazione con il server: "
                + e.getMessage()
            );

        }
    }

    public static void main(String[] args) {

        SimpleClient c = new SimpleClient();

        c.go();

    }
}

