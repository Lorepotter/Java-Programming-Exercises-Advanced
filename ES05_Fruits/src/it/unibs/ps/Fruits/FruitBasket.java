package it.unibs.ps.Fruits;
import java.util.ArrayList;

public class FruitBasket<T extends Fruit> {
	private static final String msgWeightExceptionHappenend = "Attenzione: il peso del cesto attualmente è pari a %.2fg ma è superiore al valore limite di 5000 g.";
	private static final int msgMaxValueWeight = 5000;
	private static final String msgWeightFruitBasket = "Il peso della cesta è: %.2fg.";
	private static final String msgFruitAdded = "Aggiunto: ";
	private ArrayList<T> fruitBasket;
	
	public FruitBasket() {
		this.fruitBasket = new ArrayList<>();
	}
	
	public double getWeight() {
		double weighTot = 0.00;
		for(T fruit: fruitBasket) {
			weighTot  = weighTot + fruit.getWeight(); 
		}
		return weighTot;
	}
	public void addFruits(T fruit) throws WeightException {
		fruitBasket.add(fruit);
		System.out.println(msgFruitAdded+fruit.toString());
		System.out.println(String.format(msgWeightFruitBasket, getWeight()));
		double newWeight = getWeight() + fruit.getWeight();
		if(newWeight > msgMaxValueWeight) {
			throw new WeightException(String.format(msgWeightExceptionHappenend, getWeight()));
		}
	}
}
