package bookmanagement;

import java.util.List;
import java.util.Scanner;

public class BookView {
    private final Scanner scanner = new Scanner(System.in);

    public Book createBook() {
        Book book = new Book();

        System.out.print("Enter Book ID: ");
        book.setBookId(scanner.nextLine());

        System.out.print("Enter Book Title: ");
        book.setTitle(scanner.nextLine());

        System.out.print("Enter Author Name: ");
        book.setAuthor(scanner.nextLine());

        System.out.print("Enter Book Price: ");
        book.setPrice(scanner.nextDouble());
        scanner.nextLine(); // consume newline

        return book;
    }

    public void displayBooks(List<Book> bookList) {
        System.out.println("\n--- Book Catalog ---");
        for (Book b : bookList) {
            System.out.println("ID: " + b.getBookId());
            System.out.println("Title: " + b.getTitle());
            System.out.println("Author: " + b.getAuthor());
            System.out.println("Price: ₹" + b.getPrice());
            System.out.println("-------------------------");
        }
    }

    public String askBookId() {
        System.out.print("Enter Book ID to add to Cart: ");
        return scanner.nextLine();
    }

    public void displayCart(List<Book> cartList) {
        System.out.println("\n--- Your Cart ---");
        if (cartList.isEmpty()) {
            System.out.println("Cart is empty.");
            return;
        }
        for (Book b : cartList) {
            System.out.println("Title: " + b.getTitle() + " | Price: ₹" + b.getPrice());
        }
    }
}
