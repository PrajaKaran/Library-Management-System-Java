package com.librarysystem.services;

import com.librarysystem.exceptions.BookUnavailableException;
import com.librarysystem.exceptions.ItemNotFoundException;
import com.librarysystem.models.Book;
import com.librarysystem.models.Member;
import com.librarysystem.models.Transaction;
import com.librarysystem.utils.CSVHandler;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

public class TransactionService {
    private List<Transaction> transactions;
    private BookService bookService;
    private MemberService memberService;

    public TransactionService(BookService bookService, MemberService memberService) {
        this.bookService = bookService;
        this.memberService = memberService;
        this.transactions = CSVHandler.readTransactions();
    }

    private void saveTransactions() {
        CSVHandler.writeTransactions(transactions);
    }

    public void borrowBook(String bookId, String memberId) throws ItemNotFoundException, BookUnavailableException {
        Book book = bookService.getBookById(bookId);
        Member member = memberService.getMemberById(memberId);

        if (book.getAvailableCopies() <= 0) {
            throw new BookUnavailableException("Book is currently unavailable: " + book.getTitle());
        }

        // Check if member already has this book borrowed and not returned
        boolean alreadyBorrowed = transactions.stream()
                .anyMatch(t -> t.getMemberId().equals(memberId) && t.getBookId().equals(bookId) && !t.isReturned());

        if (alreadyBorrowed) {
            System.out.println("You have already borrowed this book and not returned it yet.");
            return;
        }

        Transaction transaction = new Transaction();
        transaction.setId(UUID.randomUUID().toString().substring(0, 8)); // Short ID
        transaction.setBookId(book.getId());
        transaction.setMemberId(member.getId());
        transaction.setIssueDate(LocalDate.now());
        transaction.setDueDate(LocalDate.now().plusDays(14)); // 14 days due period

        transactions.add(transaction);
        
        book.setAvailableCopies(book.getAvailableCopies() - 1);
        bookService.updateBookAvailability(book);
        
        saveTransactions();
        System.out.println("Book borrowed successfully. Due date is " + transaction.getDueDate());
    }

    public void returnBook(String bookId, String memberId) throws ItemNotFoundException {
        // Just verify they exist
        bookService.getBookById(bookId);
        memberService.getMemberById(memberId);

        // Find active transaction
        Transaction activeTrans = transactions.stream()
                .filter(t -> t.getMemberId().equals(memberId) && t.getBookId().equals(bookId) && !t.isReturned())
                .findFirst()
                .orElse(null);

        if (activeTrans == null) {
            System.out.println("No active borrowing record found for this book and member.");
            return;
        }

        activeTrans.setReturnDate(LocalDate.now());
        
        Book book = bookService.getBookById(bookId);
        book.setAvailableCopies(book.getAvailableCopies() + 1);
        bookService.updateBookAvailability(book);
        
        saveTransactions();
        
        System.out.println("Book returned successfully on " + activeTrans.getReturnDate() + ".");
        if (activeTrans.getReturnDate().isAfter(activeTrans.getDueDate())) {
            System.out.println("Note: Book was returned late.");
        }
    }

    public List<Transaction> getTransactionsByMember(String memberId) {
        return transactions.stream()
                .filter(t -> t.getMemberId().equals(memberId))
                .collect(Collectors.toList());
    }

    public List<Transaction> getAllTransactions() {
        return new ArrayList<>(transactions);
    }
}
