package com.iffomko.spring;

import com.iffomko.spring.entity.Book;
import com.iffomko.spring.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.List;
import java.util.Scanner;

@SpringBootApplication
public class Application implements CommandLineRunner {

    private final BookService bookService;

    public Application(BookService bookService) {
        this.bookService = bookService;
    }

    public static void main(String[] args) {
		SpringApplication.run(Application.class, args);
	}

    @Override
    public void run(String... args) {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        System.out.println("=== Library Management System ===");
        System.out.println("Available commands:");
        System.out.println("1 - Add book");
        System.out.println("2 - Find book by ID");
        System.out.println("3 - List all books");
        System.out.println("4 - Find books by author");
        System.out.println("5 - Update book");
        System.out.println("6 - Delete book");
        System.out.println("0 - Exit");

        while (running) {
            System.out.print("\nEnter command: ");
            String command = scanner.nextLine();

            switch (command) {
                case "1" -> addBook(scanner);
                case "2" -> findBookById(scanner);
                case "3" -> listAllBooks();
                case "4" -> findBooksByAuthor(scanner);
                case "5" -> updateBook(scanner);
                case "6" -> deleteBook(scanner);
                case "0" -> {
                    running = false;
                    System.out.println("Goodbye!");
                }
                default -> System.out.println("Unknown command");
            }
        }
        scanner.close();
    }

    private void addBook(Scanner scanner) {
        System.out.print("Enter book ID: ");
        Long id = Long.parseLong(scanner.nextLine());

        System.out.print("Enter title: ");
        String title = scanner.nextLine();

        System.out.print("Enter author: ");
        String author = scanner.nextLine();

        System.out.print("Enter year: ");
        Integer year = Integer.parseInt(scanner.nextLine());

        System.out.print("Enter ISBN: ");
        String isbn = scanner.nextLine();

        bookService.addBook(id, title, author, year, isbn);
    }

    private void findBookById(Scanner scanner) {
        System.out.print("Enter book ID: ");
        Long id = Long.parseLong(scanner.nextLine());

        Book book = bookService.getBookById(id);
        if (book != null) {
            System.out.println("Found: " + book);
        } else {
            System.out.println("Book not found");
        }
    }

    private void listAllBooks() {
        List<Book> books = bookService.getAllBooks();
        if (books.isEmpty()) {
            System.out.println("No books in library");
        } else {
            System.out.println("All books:");
            books.forEach(System.out::println);
        }
    }

    private void findBooksByAuthor(Scanner scanner) {
        System.out.print("Enter author name: ");
        String author = scanner.nextLine();

        List<Book> books = bookService.getBooksByAuthor(author);
        if (books.isEmpty()) {
            System.out.println("No books found by author: " + author);
        } else {
            System.out.println("Books by " + author + ":");
            books.forEach(System.out::println);
        }
    }

    private void updateBook(Scanner scanner) {
        System.out.print("Enter book ID to update: ");
        Long id = Long.parseLong(scanner.nextLine());

        System.out.print("Enter new title: ");
        String title = scanner.nextLine();

        System.out.print("Enter new author: ");
        String author = scanner.nextLine();

        System.out.print("Enter new year: ");
        Integer year = Integer.parseInt(scanner.nextLine());

        System.out.print("Enter new ISBN: ");
        String isbn = scanner.nextLine();

        bookService.updateBook(id, title, author, year, isbn);
    }

    private void deleteBook(Scanner scanner) {
        System.out.print("Enter book ID to delete: ");
        Long id = Long.parseLong(scanner.nextLine());

        bookService.deleteBook(id);
    }
}
