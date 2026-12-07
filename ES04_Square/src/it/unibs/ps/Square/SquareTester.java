package it.unibs.ps.Square;
import java.util.Scanner;

public class SquareTester {
	private static final String msgSetWidghtHeightSquares = "Impostare la dimensione del lato del quadrato inserendo un valore di base e un valore di altezza che devono essere uguali: ";
	private static final String msgWidght1 = "Inserire il valore della base da usare per il primo quadrato: ";
	private static final String msgHeight1 = "Inserire il valore dell'altezza da usare per il primo quadrato: ";
	private static final String msgWidght2 = "Inserire il valore della base da usare per il secondo  quadrato: ";
	private static final String msgHeight2 = "Inserire il valore dell'altezza da usare per il secondo  quadrato: ";
	private static final String msgWidghtHeighEqual = "Attenzione: i valori inseriti di base e altezza per il quadrato sono diversi quando dovrebbero essere uguali.";
	private static final String msgGoodBye = "Arrivederci.";
	private static final String msgInputNotValidSquaresEqual = "Riprovare inserendo valori diversi per le variabili dei due quadrati.";
	private static final String msgCreationSecondSquare = "Creazione del secondo quadrato: ";
	private static final String msgCreationFirstSquare = "Creazione del primo quadrato: ";
	private static final String msgArea = "Questo quadrato ha un area pari a: %d.";
	private static final String msgX = "Inserisci il valore della coordinata x in cui centrare il quadrato da creare: ";
	private static final String msgY = "Inserisci il valore della coordinata y in cui centrare il quadrato da creare: ";
	private static final String msgLato = "Inserisci il valore lato del quadrato da creare: ";
	private static final String msgWelcome = "Benvenuto in Square, per creare due quadrati con valori diversi per calcolare le loro aree.";
	public static void main (String[] args) {
		Square square1 = new Square(0, 0, 0);
		Square square2 = new Square(0, 0, 0);
		Scanner in = new Scanner(System.in);
		boolean valid = false;
		System.out.println(msgWelcome);
		while(valid == false) {
			System.out.println(msgCreationFirstSquare);
			square1 = createSquare(in);
			System.out.println(msgCreationSecondSquare);
			square2 = createSquare(in);
			if(square1.equals(square2) == false) {
				valid = true;
			} else {
				System.out.println(msgInputNotValidSquaresEqual);
			}
		}
		calculateArea(square1, square2);
		setSizeSquaresWidghtHeight(in, square1, square2);
	}	
	
	private static Square createSquare(Scanner in) {
		int x = 0, y = 0, lato = 0;
		System.out.println(msgX);
		x = in.nextInt();
		System.out.println(msgY);
		y = in.nextInt();
		System.out.println(msgLato);
		lato = in.nextInt();
		return new Square(x, y, lato);
	}
	private static void calculateArea(Square square1, Square square2) {
		int area1 = 0, area2 = 0;
		area1 = square1.getArea();
		area2 = square2.getArea();
		if(area1 < area2) {
			System.out.println(square1.toString());
			System.out.println(String.format(msgArea,area1));
			System.out.println(square2.toString());
			System.out.println(String.format(msgArea,area2));
		} else {
			System.out.println(square2.toString());
			System.out.println(String.format(msgArea,area2));
			System.out.println(square1.toString());
			System.out.println(String.format(msgArea,area1));
		}
	}
	private static void setSizeSquaresWidghtHeight(Scanner in, Square square1, Square square2) {
		int widht1, widht2, height1, height2;
		boolean notValid = false;
		System.out.println(msgSetWidghtHeightSquares);
		System.out.println(msgWidght1);
		widht1 = in.nextInt();
		System.out.println(msgHeight1);
		height1 = in.nextInt();
		System.out.println(msgWidght2);
		widht2 = in.nextInt();
		System.out.println(msgHeight2);
		height2 = in.nextInt();
		try {
			square1.setSize(widht1, height1);
			square2.setSize(widht2, height2);
		} catch(IllegalArgumentException e) {
			System.out.println(msgWidghtHeighEqual);
			notValid = true;
			System.out.println(msgGoodBye);
		}
		if(notValid == false) {
			calculateArea(square1, square2);
			System.out.println(msgGoodBye);
		}
	}
}