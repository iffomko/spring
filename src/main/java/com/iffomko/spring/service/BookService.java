package com.iffomko.spring.service;

import com.iffomko.spring.entity.Book;

import java.util.List;

public interface BookService {
    void addBook(Long id, String title, String author, Integer year, String isbn);
    Book getBookById(Long id);
    List<Book> getAllBooks();
    List<Book> getBooksByAuthor(String author);
    void updateBook(Long id, String title, String author, Integer year, String isbn);
    void deleteBook(Long id);
}