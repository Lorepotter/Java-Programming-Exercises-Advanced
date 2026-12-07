package it.unibs.ps.BooksShop;

public class Book {
	private static final String msgBookInformations = "Questo libro si intitola: %s, è dell'autore: %s con un prezzo di: %.2f€.";
	private String title;
	private String author;
	private double price;
	
	public Book(String title, String author, double price) {
		this.title = title;
		this.author = author;
		this.price = price;
	}
	
	public String getTitle() {
		return title;
	}
	
	public String getAuthor() {
		return author;
	}
	
	public double getPrice() {
		return price;
	}
	
	public String toString() {
		return String.format(msgBookInformations, this.getTitle(), this.getAuthor(), this.getPrice());
	}
}
