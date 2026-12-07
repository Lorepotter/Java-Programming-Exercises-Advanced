package it.unibs.ps.StringMagic;
import java.util.Scanner;

public class StringMagicTester {
	private static final String msgGoodBye = "Arrivederci.";
	private static final String msgResultFreq = "Numero di volte che compare il carattere : ";
	private static final String msgInsertChar = "Inserire il carattere di cui si vuole sapere la ricorrenza all'interno della stringa: ";
	private static final String msgResultToString = "stringa usata: ";
	private static final String msgResultMaskVowel = "Risultato della stringa con mascheramento delle vocali: ";
	private static final String msgResultReverse = "Risultato della stringa con caratteri opposti: ";
	private static final String msgInsertString = "Inserisci la stringa da usare, inserendo una parola o frase: ";
	private static final String msgWelcome = "Benvenuto in String Magic per manipolare stringhe.\nPotendo ottenere la stringa con caratteri invertiti o con le vocali mascherate,\nInoltre è possibile ottenere il numero di ricorrenze di un certo carattere.";

	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		String str = "\0";
		System.out.println(msgWelcome);
		System.out.println(msgInsertString);
		str = in.nextLine();
		StringMagic s = new StringMagic(str);
		System.out.println(msgResultReverse+s.reverse());
		System.out.println(msgResultMaskVowel+s.maskVowel());
		System.out.println(msgResultToString+s.toString());
		System.out.println(msgInsertChar);
		char c = in.next().charAt(0);
		System.out.println(msgResultFreq+s.freq(c));
		System.out.println(msgGoodBye);
		in.close();
	}
}
