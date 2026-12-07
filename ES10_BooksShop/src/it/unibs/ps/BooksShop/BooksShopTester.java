package it.unibs.ps.BooksShop;
import java.util.ArrayList;

public class BooksShopTester {
	private static final String msgBooksFilteredAuthorStartsG = "Libri il cui autore inizia con la lettera G filtrati dalla lista di libri: ";
	private static final String msgBooksFilteredPriceMajor20 = "Libri con prezzo superiore a 20,00€ filtrati dalla lista di libri: ";
	private static final String msgBooksList = "Libri presenti  all'interno della lista di libri : ";

	public static void main(String[] args) {
		ArrayList<Book> booksList = new ArrayList<Book>();
		booksList.add(new Book("Il signore degli anelli", "Tolkien", 19.55));
		booksList.add(new Book("1984", "George Orwell", 18.55));
		booksList.add(new Book("Il nome della rosa", "Umberto Eco", 25.55));
		BookPredicative priceMajor20 = (book) -> {
			if(book.getPrice() > 20.00) {
				return true;
			}
			return false;
		};
		
		BookPredicative authorNameG = (book) -> {
			if(book.getAuthor().startsWith("G")) {
				return true;
			}
			return false;
		};
		System.out.println(msgBooksList);
		for(Book book: booksList) {
			System.out.println(book.toString());
		}
		ArrayList<Book> filteredBooks20 = ManagerBooks.filterBooks(booksList, priceMajor20);
		ArrayList<Book> filteredBooksG = ManagerBooks.filterBooks(booksList, authorNameG);
		System.out.println(msgBooksFilteredPriceMajor20);
		for(Book book: filteredBooks20) {
			System.out.println(book.toString());
		}
		System.out.println(msgBooksFilteredAuthorStartsG);
		for(Book book: filteredBooksG) {
			System.out.println(book.toString());
		}
	}
}
