package it.unibs.ps.Factory;

public class ElectronicProducts implements Discount<ElectronicProducts> {
	private static final String msgElettronicProductInformations = "L'articolo con il nome %s e con il prezzo di %.2f€, è un articolo di elettronica.";
	private String name;
	private double price;
	
	public ElectronicProducts(String name, double price) {
		this.name = name;
		this.price = price;
	}

	public String getName() {
		return name;
	}

	public double getPrice() {
		return price;
	}
	
	public void setPrice(double price) {
		this.price = price;
	}
	
	public String toString() {
		return String.format(msgElettronicProductInformations, this.getName(), this.getPrice());
	}
	
	public void priceWithDiscount(double discount, ElectronicProducts product) {
		double priceDiscount = product.getPrice() * discount;
		product.setPrice(product.getPrice() - priceDiscount);
	}
}
