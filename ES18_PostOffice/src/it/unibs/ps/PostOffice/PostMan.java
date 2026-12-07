package it.unibs.ps.PostOffice;
import java.util.Random;

public class PostMan extends Thread {
    private Resource r;
    private int i;

    public PostMan(Resource r, int i) {
        this.r = r;
        this.i = i;
    }

    @Override
    public void run() {
        Random random = new Random();
        try {
            while (i < 10) { 
                int numLetters = random.nextInt(10) + 1; 
                for (int j = 0; j < numLetters; j++) {
                    r.deposit(j);
                    System.out.println("Postino " + this.getName() + " ha depositato la lettera: " + j);
                    Thread.sleep(random.nextInt(100)); 
                }
                i++;
            }
        } catch (InterruptedException e) {
            System.out.println("Postino interrotto: " + this.getName());
        }
    }
}
