package it.unibs.ps.Fruits;

public abstract class Fruit {
	private double weight;
	
	public Fruit(double weight) {
		this.weight = weight;
	}
	
	public double getWeight() {
		return weight;
	}
	
	public abstract String toString();
}
