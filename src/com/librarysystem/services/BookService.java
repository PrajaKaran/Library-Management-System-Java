package com.librarysystem.services;

import com.librarysystem.exceptions.ItemNotFoundException;
import com.librarysystem.models.Book;
import com.librarysystem.utils.CSVHandler;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class BookService {
    private Map<String, Book> booksMap;

    public BookService() {
        booksMap = new HashMap<>();
        loadBooks();
    }

    private void loadBooks() {
        List<Book> books = CSVHandler.readBooks();
        for (Book b : books) {
            booksMap.put(b.getId(), b);
        }
    }

    private void saveBooks() {
        CSVHandler.writeBooks(booksMap.values().stream().collect(Collectors.toList()));
    }

    public void addBook(Book book) {
        if (booksMap.containsKey(book.getId())) {
            System.out.println("Book with this ID already exists.");
            return;
        }
        booksMap.put(book.getId(), book);
        saveBooks();
        System.out.println("Book added successfully.");
    }

    public void updateBook(String id, String newTitle, String newAuthor, int newTotalCopies) throws ItemNotFoundException {
        Book book = getBookById(id);
        book.setTitle(newTitle);
        book.setAuthor(newAuthor);
        
        int difference = newTotalCopies - book.getTotalCopies();
        book.setTotalCopies(newTotalCopies);
        book.setAvailableCopies(book.getAvailableCopies() + difference);
        
        saveBooks();
        System.out.println("Book updated successfully.");
    }

    public void deleteBook(String id) throws ItemNotFoundException {
        if (!booksMap.containsKey(id)) {
            throw new ItemNotFoundException("Book not found with ID: " + id);
        }
        booksMap.remove(id);
        saveBooks();
        System.out.println("Book deleted successfully.");
    }

    public Book getBookById(String id) throws ItemNotFoundException {
        Book book = booksMap.get(id);
        if (book == null) {
            throw new ItemNotFoundException("Book not found with ID: " + id);
        }
        return book;
    }

    public List<Book> getAllBooks() {
        return booksMap.values().stream().collect(Collectors.toList());
    }

    // Method called by TransactionService
    public void updateBookAvailability(Book book) {
        booksMap.put(book.getId(), book);
        saveBooks();
    }
}
