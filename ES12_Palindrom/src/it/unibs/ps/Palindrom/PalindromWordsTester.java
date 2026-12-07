package it.unibs.ps.Palindrom;

public class PalindromWordsTester {
	private static final String msgWordIsNotPalindrom = "La parola %s non è una parola palindroma.";
	private static final String msgWordIsPalindrom = "La parola %s è una parola palindroma.";

	public static void main(String[] args) {
		String word = "aitopinonavevanonipoti";
		boolean check;
		PalindromPredicative verificatePalindrom = (input) -> {
			String reverse = "";
			for(int i = input.length() - 1; i >= 0; i--) {
				reverse = reverse + input.charAt(i);
			}
			if(input.equalsIgnoreCase(reverse)) {
				return true;
			}
			return false;
		};
		check = verificatePalindrom.isPalindrom(word);
		if(check == true) {
			System.out.println(String.format(msgWordIsPalindrom, word));
		} else if(check == false){
			System.out.println(String.format(msgWordIsNotPalindrom, word));
		} else {
			
		}
	}
}
