package com.librarysystem.utils;

import com.librarysystem.models.Book;
import com.librarysystem.models.Member;
import com.librarysystem.models.Transaction;

import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class CSVHandler {
    private static final String BOOKS_FILE = "data/books.csv";
    private static final String MEMBERS_FILE = "data/members.csv";
    private static final String TRANSACTIONS_FILE = "data/transactions.csv";

    // --- Book Serialization ---
    public static List<Book> readBooks() {
        List<Book> books = new ArrayList<>();
        File file = new File(BOOKS_FILE);
        if (!file.exists()) return books;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] parts = line.split(",", -1);
                if (parts.length >= 5) {
                    books.add(new Book(parts[0], parts[1], parts[2], 
                                       Integer.parseInt(parts[3]), Integer.parseInt(parts[4])));
                }
            }
        } catch (IOException e) {
            System.err.println("Error reading books data: " + e.getMessage());
        }
        return books;
    }

    public static void writeBooks(List<Book> books) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(BOOKS_FILE))) {
            for (Book b : books) {
                pw.println(b.getId() + "," + b.getTitle() + "," + b.getAuthor() + "," + 
                           b.getTotalCopies() + "," + b.getAvailableCopies());
            }
        } catch (IOException e) {
            System.err.println("Error writing books data: " + e.getMessage());
        }
    }

    // --- Member Serialization ---
    public static List<Member> readMembers() {
        List<Member> members = new ArrayList<>();
        File file = new File(MEMBERS_FILE);
        if (!file.exists()) return members;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] parts = line.split(",", -1);
                if (parts.length >= 3) {
                    members.add(new Member(parts[0], parts[1], parts[2]));
                }
            }
        } catch (IOException e) {
            System.err.println("Error reading members data: " + e.getMessage());
        }
        return members;
    }

    public static void writeMembers(List<Member> members) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(MEMBERS_FILE))) {
            for (Member m : members) {
                pw.println(m.getId() + "," + m.getName() + "," + m.getContact());
            }
        } catch (IOException e) {
            System.err.println("Error writing members data: " + e.getMessage());
        }
    }

    // --- Transaction Serialization ---
    public static List<Transaction> readTransactions() {
        List<Transaction> transactions = new ArrayList<>();
        File file = new File(TRANSACTIONS_FILE);
        if (!file.exists()) return transactions;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] parts = line.split(",", -1);
                if (parts.length >= 6) {
                    LocalDate issueDate = parts[3].isEmpty() ? null : LocalDate.parse(parts[3]);
                    LocalDate dueDate = parts[4].isEmpty() ? null : LocalDate.parse(parts[4]);
                    LocalDate returnDate = parts[5].isEmpty() ? null : LocalDate.parse(parts[5]);
                    
                    transactions.add(new Transaction(parts[0], parts[1], parts[2], issueDate, dueDate, returnDate));
                }
            }
        } catch (IOException e) {
            System.err.println("Error reading transactions data: " + e.getMessage());
        }
        return transactions;
    }

    public static void writeTransactions(List<Transaction> transactions) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(TRANSACTIONS_FILE))) {
            for (Transaction t : transactions) {
                String issueDate = t.getIssueDate() != null ? t.getIssueDate().toString() : "";
                String dueDate = t.getDueDate() != null ? t.getDueDate().toString() : "";
                String returnDate = t.getReturnDate() != null ? t.getReturnDate().toString() : "";
                
                pw.println(t.getId() + "," + t.getBookId() + "," + t.getMemberId() + "," + 
                           issueDate + "," + dueDate + "," + returnDate);
            }
        } catch (IOException e) {
            System.err.println("Error writing transactions data: " + e.getMessage());
        }
    }
}
