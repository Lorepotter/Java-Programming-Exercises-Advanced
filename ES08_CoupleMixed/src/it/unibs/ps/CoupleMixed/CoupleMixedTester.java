package it.unibs.ps.CoupleMixed;

public class CoupleMixedTester {

	private static final String msgCheckOmogenity = "I due oggetti sono dello stesso tipo: ";

	public static void main(String[] args) {
		CoupleMixed<String, Integer> coupleMixed = new CoupleMixed<String, Integer>("ciao", 10);
		System.out.println(coupleMixed.toString());
		System.out.println(msgCheckOmogenity+coupleMixed.checkOmogenity());

	}

}
