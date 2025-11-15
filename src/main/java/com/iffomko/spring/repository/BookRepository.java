package com.iffomko.spring.repository;

import com.iffomko.spring.entity.Book;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class BookRepository implements CrudRepository<Book, Long> {

    private final List<Book> bookContainer;

    @Autowired
    public BookRepository(List<Book> bookContainer) {
        this.bookContainer = bookContainer;
    }

    @Override
    public void create(Book book) {
        bookContainer.add(book);
    }

    @Override
    public Book read(Long id) {
        return bookContainer.stream()
                .filter(book -> book.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    @Override
    public void update(Book book) {
        Optional<Book> existingBook = bookContainer.stream()
                .filter(b -> b.getId().equals(book.getId()))
                .findFirst();

        existingBook.ifPresent(b -> {
            b.setTitle(book.getTitle());
            b.setAuthor(book.getAuthor());
            b.setYear(book.getYear());
            b.setIsbn(book.getIsbn());
        });
    }

    @Override
    public void delete(Long id) {
        bookContainer.removeIf(book -> book.getId().equals(id));
    }

    public List<Book> findAll() {
        return bookContainer;
    }

    public List<Book> findByAuthor(String author) {
        return bookContainer.stream()
                .filter(book -> book.getAuthor().equalsIgnoreCase(author))
                .toList();
    }
}