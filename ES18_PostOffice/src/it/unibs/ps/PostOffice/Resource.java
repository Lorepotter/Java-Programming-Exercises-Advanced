package it.unibs.ps.PostOffice;

public class Resource {
    private int[] buffer;
    private int withdraw;
    private int deposit;
    private int count; 

    public Resource() {
        this.buffer = new int[30];
        this.withdraw = 0;
        this.deposit = 0;
        this.count = 0;
    }

    public synchronized void deposit(int M) throws InterruptedException {
        while (count == buffer.length) {
            wait(); 
        }
        buffer[deposit] = M;
        deposit = (deposit + 1) % buffer.length;
        count++;
        System.out.println("Lettera depositata: " + M);
        notifyAll(); 
    }

        public synchronized int withdraw() throws InterruptedException {
        while (count == 0) {
            wait(); 
        }
        int message = buffer[withdraw];
        withdraw = (withdraw + 1) % buffer.length; 
        count--;
        System.out.println("Lettera prelevata: " + message);
        notifyAll(); 
        return message;
    }
}
