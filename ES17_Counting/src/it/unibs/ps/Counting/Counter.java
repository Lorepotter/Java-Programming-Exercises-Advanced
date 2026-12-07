package it.unibs.ps.Counting;

public class Counter {
	private int c;
	
	public Counter(int i) {
		this.c = i;
	}
	
	public synchronized void increment() {
        this.c++;
        System.out.println("Il contatore è stato aumentato a: " + c);
    }

    public synchronized void decrement() {
        this.c--;
        System.out.println("Il contatore è decrementato a: " + c);
    }

}
