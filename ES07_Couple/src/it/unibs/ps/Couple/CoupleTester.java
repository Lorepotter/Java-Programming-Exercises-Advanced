package it.unibs.ps.Couple;

public class CoupleTester {

	public static void main(String[] args) {
		Couple<String> couple = new Couple<String>("ciao", "tutti");
		System.out.println(couple.toString());
		couple.reverse();
		System.out.println(couple.toString());
		System.out.println(couple.minor());
	}

}
