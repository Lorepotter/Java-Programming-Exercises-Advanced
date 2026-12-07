package it.unibs.ps.Fruits;

public class FruitsTester {

	public static void main(String[] args) {
		FruitBasket<Fruit> fruitBasket = new FruitBasket<Fruit>();
		try {
			for(int i = 0; i < 10; i++) {
				Apple apple = new Apple(520);
				fruitBasket.addFruits(apple);;
			}
		} catch(WeightException e) {
			System.out.println(e.getMessage());
		}

	}

}
