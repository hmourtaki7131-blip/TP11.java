package tp11;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.HashMap;
import java.util.Map;

public class Library {

    private List<Book> books = new ArrayList<>();

    private Set<String> categories = new HashSet<>();

    private Map<String, Book> isbnIndex = new HashMap<>();

    private Map<Book, String> loans = new HashMap<>();

    // Ajouter un livre
    public void addBook(Book book) {
        books.add(book);
    }

    // Ajouter une catégorie
    public void addCategory(String category) {
        categories.add(category);
    }

    // Récupérer les livres
    public List<Book> getBooks() {
        return books;
    }

    // Ajouter un livre avec son ISBN
    public void addBookIndexed(Book book) {
        books.add(book);
        isbnIndex.put(book.getIsbn(), book);
    }

    // Rechercher un livre par ISBN
    public Book findByIsbn(String isbn) {
        return isbnIndex.get(isbn);
    }

    // Emprunter un livre
    public boolean borrowBook(Book book, String borrower) {

        if (!loans.containsKey(book)) {
            loans.put(book, borrower);
            return true;
        }

        return false;
    }

    // Retourner un livre
    public void returnBook(Book book) {
        loans.remove(book);
    }
}