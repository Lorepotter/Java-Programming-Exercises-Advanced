package it.unibs.ps.CoupleMixed;

public class CoupleMixed<T, F> {
	private static final String msgPoint = ".";
	private static final String msgSecondObject = ". Secondo: ";
	private static final String msgFirstObject = "Primo: ";
	private T first;
	private F second;
	
	public CoupleMixed(T first, F second) {
		this.first = first;
		this.second = second;
	}
	
	public T getFirst() {
		return first;
	}
	
	public F getSecond() {
		return second;
	}
	
	public boolean checkOmogenity() {
		if(this.first.getClass() == this.second.getClass()) {
			return true;
		}
		return false;
	}
	
	public String toString() {
		return msgFirstObject+getFirst()+msgSecondObject+getSecond()+msgPoint;
	}
}
