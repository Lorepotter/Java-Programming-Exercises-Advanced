package it.unibs.ps.StringMagic;

public class StringMagic {
	private String baseString;
	
	public StringMagic(String string) {
		this.baseString = string;
	}
	
	public String reverse() {
		String r = "";
		for(int i = baseString.length()-1; i >= 0; i--) {
			r += baseString.charAt(i);
		}
		return r;
	}
	
	public String maskVowel() {
		return baseString.replaceAll("(?i)[aeiou]", "*");
	}
	
	public int freq(char c) {
		int count = 0;
		for(int i = 0; i< baseString.length(); i++) {
			if(baseString.charAt(i) == c) {
				count++;
			}
		}
		return count;
	}
	
	public String toString() {
		return baseString;
	}
}
