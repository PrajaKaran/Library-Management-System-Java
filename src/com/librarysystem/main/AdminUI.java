package com.librarysystem.main;

import com.librarysystem.exceptions.ItemNotFoundException;
import com.librarysystem.models.Book;
import com.librarysystem.models.Member;
import com.librarysystem.models.Transaction;
import com.librarysystem.services.BookService;
import com.librarysystem.services.MemberService;
import com.librarysystem.services.TransactionService;
import com.librarysystem.utils.ConsoleUtils;

import java.util.List;

public class AdminUI {
    private BookService bookService;
    private MemberService memberService;
    private TransactionService transactionService;

    public AdminUI(BookService bookService, MemberService memberService, TransactionService transactionService) {
        this.bookService = bookService;
        this.memberService = memberService;
        this.transactionService = transactionService;
    }

    public void showMenu() {
        boolean running = true;
        while (running) {
            ConsoleUtils.printSeparator();
            System.out.println("--- Admin Panel ---");
            System.out.println("1. Add a New Book");
            System.out.println("2. Update an Existing Book");
            System.out.println("3. Delete a Book");
            System.out.println("4. View All Books");
            System.out.println("5. Register a New Member");
            System.out.println("6. View All Members");
            System.out.println("7. View All Transactions");
            System.out.println("8. Back to Main Menu");
            
            int choice = ConsoleUtils.readInt("Enter your choice: ");
            
            switch (choice) {
                case 1: addBook(); break;
                case 2: updateBook(); break;
                case 3: deleteBook(); break;
                case 4: viewAllBooks(); break;
                case 5: addMember(); break;
                case 6: viewAllMembers(); break;
                case 7: viewAllTransactions(); break;
                case 8: running = false; break;
                default: System.out.println("Invalid choice.");
            }
        }
    }

    private void addBook() {
        System.out.println("\n[Add Book]");
        String id = ConsoleUtils.readString("Enter Book ID: ");
        String title = ConsoleUtils.readString("Enter Book Title: ");
        String author = ConsoleUtils.readString("Enter Book Author: ");
        int copies = ConsoleUtils.readInt("Enter Total Copies: ");
        
        Book book = new Book(id, title, author, copies, copies);
        bookService.addBook(book);
    }

    private void updateBook() {
        System.out.println("\n[Update Book]");
        String id = ConsoleUtils.readString("Enter Book ID to Update: ");
        try {
            Book existing = bookService.getBookById(id);
            System.out.println("Current details: " + existing);
            String title = ConsoleUtils.readString("Enter New Title: ");
            String author = ConsoleUtils.readString("Enter New Author: ");
            int copies = ConsoleUtils.readInt("Enter New Total Copies: ");
            
            bookService.updateBook(id, title, author, copies);
        } catch (ItemNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }

    private void deleteBook() {
        System.out.println("\n[Delete Book]");
        String id = ConsoleUtils.readString("Enter Book ID to Delete: ");
        try {
            bookService.deleteBook(id);
        } catch (ItemNotFoundException e) {
            System.out.println(e.getMessage());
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

    private void addMember() {
        System.out.println("\n[Register Member]");
        String id = ConsoleUtils.readString("Enter Member ID: ");
        String name = ConsoleUtils.readString("Enter Member Name: ");
        String contact = ConsoleUtils.readString("Enter Member Contact: ");
        
        Member member = new Member(id, name, contact);
        memberService.addMember(member);
    }

    private void viewAllMembers() {
        System.out.println("\n[All Members]");
        List<Member> members = memberService.getAllMembers();
        if (members.isEmpty()) {
            System.out.println("No members registered yet.");
        } else {
            for (Member m : members) {
                System.out.println(m);
            }
        }
    }

    private void viewAllTransactions() {
        System.out.println("\n[All Transactions]");
        List<Transaction> transactions = transactionService.getAllTransactions();
        if (transactions.isEmpty()) {
            System.out.println("No transactions found.");
        } else {
            for (Transaction t : transactions) {
                System.out.println(t);
            }
        }
    }
}
