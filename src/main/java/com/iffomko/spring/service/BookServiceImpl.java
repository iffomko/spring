package com.iffomko.spring.service;

import com.iffomko.spring.entity.Book;
import com.iffomko.spring.repository.BookRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookServiceImpl implements BookService {

    private final BookRepository bookRepository;

    @Value("${app.name}")
    private String appName;

    @Value("${app.version}")
    private String appVersion;

    @Autowired
    public BookServiceImpl(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    @PostConstruct
    public void init() {
        System.out.println("=== " + appName + " v" + appVersion + " ===");
        System.out.println("Book service initialized successfully!");
    }

    @Override
    public void addBook(Long id, String title, String author, Integer year, String isbn) {
        Book book = new Book(id, title, author, year, isbn);
        bookRepository.create(book);
        System.out.println("Book added: " + book);
    }

    @Override
    public Book getBookById(Long id) {
        return bookRepository.read(id);
    }

    @Override
    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    @Override
    public List<Book> getBooksByAuthor(String author) {
        return bookRepository.findByAuthor(author);
    }

    @Override
    public void updateBook(Long id, String title, String author, Integer year, String isbn) {
        Book book = new Book(id, title, author, year, isbn);
        bookRepository.update(book);
        System.out.println("Book updated: " + book);
    }

    @Override
    public void deleteBook(Long id) {
        Book book = bookRepository.read(id);
        if (book != null) {
            bookRepository.delete(id);
            System.out.println("Book deleted: " + book);
        } else {
            System.out.println("Book with id " + id + " not found");
        }
    }
}