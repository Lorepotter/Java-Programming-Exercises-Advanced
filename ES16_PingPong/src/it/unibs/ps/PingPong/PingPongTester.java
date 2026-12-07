package it.unibs.ps.PingPong;
import java.util.ArrayList;
import java.util.List;

public class PingPongTester {
	public static void main(String[] args) throws InterruptedException {
        List<PingPong> threads = new ArrayList<>();
        threads.add(new PingPong("Ping 1"));
        threads.add(new PingPong("Pong 2"));
        threads.add(new PingPong("Ping 3"));
        for (PingPong thread : threads) {
            thread.start();
        }
        Thread.sleep(5000);
        for (PingPong thread : threads) {
            thread.stopRunning();
        }
        System.out.println("Tutti i thread sono stati terminati.");
    }
}
