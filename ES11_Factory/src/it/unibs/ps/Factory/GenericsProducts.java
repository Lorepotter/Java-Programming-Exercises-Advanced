package it.unibs.ps.Factory;

public class GenericsProducts {
	private static final String msgGenericProductInformations = "L'articolo con il nome %s e con il prezzo di %.2f€, è un articolo generico.";
	private String name;
	private double price;
	
	public GenericsProducts(String name, double price) {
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
		return String.format(msgGenericProductInformations, this.getName(), this.getPrice());
	}
}
