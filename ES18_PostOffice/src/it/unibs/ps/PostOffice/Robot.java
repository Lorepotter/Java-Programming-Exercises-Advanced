package it.unibs.ps.PostOffice;

public class Robot extends Thread {
    private Resource r;

    public Robot(Resource r) {
        this.r = r;
    }

    @Override
    public void run() {
        try {
            while (!isInterrupted()) { 
                int message = r.withdraw();
                System.out.println("Robot " + this.getName() + " ha prelevato la lettera: " + message);
            }
        } catch (InterruptedException e) {
            System.out.println("Robot interrotto: " + this.getName());
        }
    }
}
