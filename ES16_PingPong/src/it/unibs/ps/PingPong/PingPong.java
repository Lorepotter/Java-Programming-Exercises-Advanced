package it.unibs.ps.PingPong;

public class PingPong extends Thread {
    private String message;
    private boolean running = true; // Flag per controllare il ciclo

    public PingPong(String msg) {
        this.message = msg;
    }

    @Override
    public void run() {
        try {
            while (running) { 
                System.out.println(message);
                Thread.sleep(1000); 
            }
        } catch (InterruptedException e) {
            System.out.println("Thread interrotto.");
        } catch (Exception e) {
            System.out.println("Errore verificato: ");
            e.printStackTrace();
        }
    }

    public void stopRunning() {
        running = false; 
    }
}