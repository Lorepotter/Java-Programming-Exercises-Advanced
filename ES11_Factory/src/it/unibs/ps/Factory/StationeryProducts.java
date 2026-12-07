package it.unibs.ps.Factory;

public class StationeryProducts implements Discount<StationeryProducts> {
	private static final String msgStationeryProductInformations = "L'articolo con il nome %s e con il prezzo di %.2f€, è un articolo di cartoleria.";
	private String name;
	private double price;
	
	public StationeryProducts(String name, double price) {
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
		return String.format(msgStationeryProductInformations, this.getName(), this.getPrice());
	}
	
	public void priceWithDiscount(double discount, StationeryProducts product) {
		double priceDiscount = product.getPrice() * discount;
		product.setPrice(product.getPrice() - priceDiscount);
	}
}
