package it.unibs.ps.Couple;

public class Couple<T extends  Comparable<T>> {
	private static final String msgFirstObject = "Primo: ";
	private static final String msgSecondObject = ". Secondo: ";
	private static final String msgPoint = ".";
	private T first;
	private T second;
	
	public Couple(T first, T second) {
		this.first = first;
		this.second = second;
	}
	
	public T getFirst() {
		return first;
	}
	
	public T getSecond() {
		return second;
	}
	
	public void reverse() {
		T tmp = this.first;
		this.first = this.second;
		this.second = tmp;
	}
	
	public String toString() {
		return msgFirstObject+getFirst()+msgSecondObject+getSecond()+msgPoint;
	}
	
	public T minor() {
		if(first.compareTo(second) <= 0) {
			return first;
		} else {
			return second;
		}
	}
}
