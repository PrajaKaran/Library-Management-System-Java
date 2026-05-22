package com.librarysystem.main;

import com.librarysystem.exceptions.BookUnavailableException;
import com.librarysystem.exceptions.ItemNotFoundException;
import com.librarysystem.models.Book;
import com.librarysystem.models.Member;
import com.librarysystem.models.Transaction;
import com.librarysystem.services.BookService;
import com.librarysystem.services.MemberService;
import com.librarysystem.services.TransactionService;
import com.librarysystem.utils.ConsoleUtils;

import java.util.List;

public class MemberUI {
    private BookService bookService;
    private MemberService memberService;
    private TransactionService transactionService;

    public MemberUI(BookService bookService, MemberService memberService, TransactionService transactionService) {
        this.bookService = bookService;
        this.memberService = memberService;
        this.transactionService = transactionService;
    }

    public void showMenu() {
        ConsoleUtils.printSeparator();
        System.out.println("--- Member Login ---");
        String memberId = ConsoleUtils.readString("Enter your Member ID: ");
        
        Member member;
        try {
            member = memberService.getMemberById(memberId);
            System.out.println("Welcome, " + member.getName() + "!");
        } catch (ItemNotFoundException e) {
            System.out.println(e.getMessage());
            System.out.println("Please contact Admin to register.");
            return;
        }

        boolean running = true;
        while (running) {
            ConsoleUtils.printSeparator();
            System.out.println("--- Member Panel ---");
            System.out.println("1. View All Books");
            System.out.println("2. Borrow a Book");
            System.out.println("3. Return a Book");
            System.out.println("4. View My Transactions");
            System.out.println("5. Logout");
            
            int choice = ConsoleUtils.readInt("Enter your choice: ");
            
            switch (choice) {
                case 1: viewAllBooks(); break;
                case 2: borrowBook(member.getId()); break;
                case 3: returnBook(member.getId()); break;
                case 4: viewMyTransactions(member.getId()); break;
                case 5: running = false; break;
                default: System.out.println("Invalid choice.");
            }
        }
    }

    private void viewAllBooks() {
        System.out.println("\n[All Books]");
        List<Book> books = bookService.getAllBooks();
        if (books.isEmpty()) {
            System.out.println("No books available in the library.");
        } else {
            for (Book b : books) {
                System.out.println(b);
            }
        }
    }

    private void borrowBook(String memberId) {
        System.out.println("\n[Borrow Book]");
        String bookId = ConsoleUtils.readString("Enter Book ID to borrow: ");
        try {
            transactionService.borrowBook(bookId, memberId);
        } catch (ItemNotFoundException | BookUnavailableException e) {
            System.out.println(e.getMessage());
        }
    }

    private void returnBook(String memberId) {
        System.out.println("\n[Return Book]");
        String bookId = ConsoleUtils.readString("Enter Book ID to return: ");
        try {
            transactionService.returnBook(bookId, memberId);
        } catch (ItemNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }

    private void viewMyTransactions(String memberId) {
        System.out.println("\n[My Transactions]");
        List<Transaction> transactions = transactionService.getTransactionsByMember(memberId);
        if (transactions.isEmpty()) {
            System.out.println("You have no transactions.");
        } else {
            for (Transaction t : transactions) {
                System.out.println(t);
            }
        }
    }
}
