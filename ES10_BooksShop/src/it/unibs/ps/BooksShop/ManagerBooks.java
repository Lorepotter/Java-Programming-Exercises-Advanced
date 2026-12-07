package it.unibs.ps.BooksShop;
import java.util.ArrayList;

public class ManagerBooks {
	public static ArrayList<Book> filterBooks(ArrayList<Book> booksList, BookPredicative predicative) {
		ArrayList<Book> filteredBooks = new ArrayList<Book>();
		for(Book book: booksList) {
			if(predicative.test(book) == true) {
				filteredBooks.add(book);
			}
		}
		return filteredBooks;
	}
}
