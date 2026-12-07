package it.unibs.ps.CoupleOrdered;

public class CoupleOrderedTester {

	public static void main(String[] args) {
		CoupleOrdered<String> coupleStrings = new CoupleOrdered<String>("ciao", "come va");
		CoupleOrdered<Integer> coupleIntegers = new CoupleOrdered<Integer>(10, 102);
		CoupleOrdered<Double> coupleDoubles = new CoupleOrdered<Double>(10.05, 23.55);
		System.out.println(coupleStrings.toString());
		coupleStrings.orderCouple();
		System.out.println(coupleStrings.toString());
		System.out.println(coupleIntegers.toString());
		coupleIntegers.orderCouple();
		System.out.println(coupleIntegers.toString());
		System.out.println(coupleDoubles.toString());
		coupleDoubles.orderCouple();
		System.out.println(coupleDoubles.toString());
	}
}
