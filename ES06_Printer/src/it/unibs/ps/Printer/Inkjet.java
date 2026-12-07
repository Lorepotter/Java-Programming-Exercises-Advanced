package it.unibs.ps.Printer;

public class Inkjet implements Technology {
	private static final String msgPrinterInkjet = "Questa stampamte è a getto d'inchiostro.";

	public void print() {
		System.out.println(msgPrinterInkjet);
	}
}
