package it.unibs.ps.Fruits;

public class Orange extends Fruit {
	private static final String msgOrange = "Questa è un'arancia di peso: %.2fg.";

	public Orange(double weight) {
		super(weight);
	}
	
	public String toString() {
		return String.format(msgOrange, this.getWeight());
	}
}
