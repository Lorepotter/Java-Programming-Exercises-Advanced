package it.unibs.ps.Counting;

public class CompetingProc extends Thread {
    private Counter r;
    private int t;
    private int maxOperations;   

    public CompetingProc(Counter cont, int value, int maxOperations) {
        this.r = cont;
        this.t = value;
        this.maxOperations = maxOperations;
    }

    @Override
    public void run() {
        for (int i = 0; i < maxOperations; i++) {
            if (t > 0) {
                r.increment();
            } else if (t < 0) {
                r.decrement();
            }
            try {
                Thread.sleep(100); 
            } catch (InterruptedException e) {
                System.out.println("Thread interrotto.");
                break;
            }
        }
        System.out.println("Thread terminato: " + this.getName());
    }
}
