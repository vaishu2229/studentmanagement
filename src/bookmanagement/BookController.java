package bookmanagement;

import java.util.ArrayList;
import java.util.List;

public class BookController {
    private final List<Book> bookCatalog;
    private final List<Book> cart;
    private final BookView bookView;

    public BookController() {
        bookCatalog = new ArrayList<>();
        cart = new ArrayList<>();
        bookView = new BookView();
    }

    public void addBookToCatalog() {
        Book book = bookView.createBook();
        bookCatalog.add(book);
        System.out.println("Book added to catalog successfully!");
    }

    public void displayBookCatalog() {
        bookView.displayBooks(bookCatalog);
    }

    public void addToCart() {
        String id = bookView.askBookId();
        for (Book b : bookCatalog) {
            if (b.getBookId().equalsIgnoreCase(id)) {
                cart.add(b);
                System.out.println("Book added to cart.");
                return;
            }
        }
        System.out.println("Book not found in catalog.");
    }

    public void viewCart() {
        bookView.displayCart(cart);
    }
}
