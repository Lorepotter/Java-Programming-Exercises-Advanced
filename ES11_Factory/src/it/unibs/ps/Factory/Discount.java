package it.unibs.ps.Factory;

public interface Discount<T> {
	public void priceWithDiscount(double discount, T product);
}
