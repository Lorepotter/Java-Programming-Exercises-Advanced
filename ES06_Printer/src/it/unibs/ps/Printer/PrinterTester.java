package it.unibs.ps.Printer;

public class PrinterTester {
	public static void main(String[] args) {
		Inkjet printerInkjet = new Inkjet();
		Laser printerLaser = new Laser();
		Printer<Inkjet> printer1 = new Printer<Inkjet>(printerInkjet);
		Printer<Laser> printer2 = new Printer<Laser>(printerLaser);
		printerInkjet.print();
		printerLaser.print();
		printer1.print();
		printer2.print();
	}
}
