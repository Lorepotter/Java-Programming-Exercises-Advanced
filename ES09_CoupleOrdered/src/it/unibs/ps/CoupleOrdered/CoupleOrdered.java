package it.unibs.ps.CoupleOrdered;

public class CoupleOrdered<T extends Comparable<T>> {
	private T first;
	private T second;
	
	public CoupleOrdered(T first, T second) {
		this.first = first;
		this.second = second;
	}
	
	public T getFirst() {
		return first;
	}
	
	public T getSecond() {
		return second;
	}
	
	public void setFirst(T first) {
		this.first = first;
	}
	
	public void setSecond(T second) {
		this.second = second;
	}
	
	public String toString() {
		return "Primo: "+this.getFirst()+". Secondo: "+this.getSecond()+".";
	}
	public void orderCouple() {
		T seecond = this.getFirst();
		T fiirst = this.getSecond();
		if(second.compareTo(first) > 0) {
			this.setSecond(seecond);;
			this.setFirst(fiirst);
		}
		else {
			this.setFirst(seecond);
				this.setSecond(fiirst);
		}
	}
}
