package it.unibs.ps.ComparateArrays;
import java.util.Arrays;
import java.util.Comparator;

public class Comparatee {
	private static String[] names = new String[]{"Thomas", "James", "Clarissa", "Tom", "Lucas", "Jennifer"};
	public static void main(String[] args) {
		Comparator<String> comparatorLenght = (first, second) -> {
			return -(Integer.compare(first.length(), second.length()));
		};
		Comparator<String> comparatorLenghtReverse = (first, second) -> {
			return (Integer.compare(first.length(), second.length()));
		};
		Comparator<String> comparatorAlfabethicOrder = (first, second) -> {
			return (first.compareTo(second));
		};
		Comparator<String> comparatorAlfabethicOrderReverse = (first, second) -> {
			return -(first.compareTo(second));
		};
		Comparator<String> comparatorAlfabethicOrderAndLenghtReverse = (first, second) -> {
			int result = -Integer.compare(first.length(), second.length());
            if (result == 0) {
            	result = first.compareTo(second);
            }
            return result;
		};
		System.out.println("Lista di nomi:"+Arrays.asList(names));
		Arrays.sort(names, comparatorLenght);
		System.out.println("Lista di nomi ordinati per lunghezza: "+Arrays.asList(names));
		Arrays.sort(names, comparatorLenghtReverse);
		System.out.println("Lista di nomi ordinati per lunghezza al contrario: "+Arrays.asList(names));
		Arrays.sort(names, comparatorAlfabethicOrder);
		System.out.println("Lista di nomi ordinati per ordine alfabetico: "+Arrays.asList(names));
		Arrays.sort(names, comparatorAlfabethicOrderReverse);
		System.out.println("Lista di nomi ordinati per ordine alfabetico al contrario: "+Arrays.asList(names));
		Arrays.sort(names, comparatorAlfabethicOrderAndLenghtReverse);
		System.out.println("Lista di nomi ordinati per lunghezza al contrario e ordine alfabetico: "+Arrays.asList(names));
	}
}
