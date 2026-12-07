package it.unibs.ps.Printer;

public class Laser implements Technology {
	private static final String msgPrinterLaser = "Questa stampante è a laser.";

	public void print() {
		System.out.println(msgPrinterLaser);
	}
}
