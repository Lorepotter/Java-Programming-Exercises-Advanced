package it.unibs.ps.Counting;
import java.util.Random;

public class TestMutex {
    public static void main(String[] args) {
        CompetingProc[] values = new CompetingProc[30];
        Counter count = new Counter(10);
        Random random = new Random();
        for (int i = 0; i < 30; i++) {
            int processType = random.nextBoolean() ? 1 : -1; 
            int maxOperations = random.nextInt(20) + 10;     
            values[i] = new CompetingProc(count, processType, maxOperations);
        }
        for (CompetingProc proc : values) {
            proc.start();
        }
        for (CompetingProc proc : values) {
            try {
                proc.join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        System.out.println("Tutti i thread hanno terminato.");
    }
}
