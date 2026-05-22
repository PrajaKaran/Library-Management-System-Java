package com.librarysystem.main;

import com.librarysystem.services.BookService;
import com.librarysystem.services.MemberService;
import com.librarysystem.services.TransactionService;
import com.librarysystem.utils.ConsoleUtils;

public class Main {
    public static void main(String[] args) {
        System.out.println("==========================================");
        System.out.println("   Welcome to Library Management System   ");
        System.out.println("==========================================");

        BookService bookService = new BookService();
        MemberService memberService = new MemberService();
        TransactionService transactionService = new TransactionService(bookService, memberService);

        AdminUI adminUI = new AdminUI(bookService, memberService, transactionService);
        MemberUI memberUI = new MemberUI(bookService, memberService, transactionService);

        boolean running = true;
        while (running) {
            ConsoleUtils.printSeparator();
            System.out.println("Main Menu:");
            System.out.println("1. Admin Panel");
            System.out.println("2. Member Panel");
            System.out.println("3. Exit");
            
            int choice = ConsoleUtils.readInt("Enter your choice: ");
            
            switch (choice) {
                case 1:
                    adminUI.showMenu();
                    break;
                case 2:
                    memberUI.showMenu();
                    break;
                case 3:
                    System.out.println("Exiting the system. Goodbye!");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
}
