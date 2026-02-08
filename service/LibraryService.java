package service;

import java.util.Scanner;

import dto.Book;
import dto.User;

public class LibraryService {

    private final Scanner scanner = new Scanner(System.in);

    public void displayMainMenu() {
        int choice;
        do {
            System.out.println("Library Management System");
            System.out.println("1. Book Management");
            System.out.println("2. Member Management");
            System.out.println("3. Loan Management");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            choice = readInt();

            switch (choice) {
                case 1:
                    bookManagement();
                    break;
                case 2:
                    memberManagement();
                    break;
                case 3:
                    loanManagement();
                    break;
                case 4:
                    System.out.println("Exiting the program...");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 4);

        // close once at the very end (optional, but ok here since program ends)
        scanner.close();
    }

    public void bookManagement() {
        int choice;
        BookService bookService = new BookService(scanner);

        do {
            System.out.println("Book Management");
            System.out.println("1. Add Book");
            System.out.println("2. Remove Book");
            System.out.println("3. Search Book");
            System.out.println("4. Display All Books");
            System.out.println("5. Return to Main Menu");
            System.out.print("Enter your choice: ");

            choice = readInt();

            switch (choice) {
                case 1:
                    bookService.addRecord();
                    break;
                case 2:
                    bookService.deleteRecord();
                    break;
                case 3:
                    System.out.println("Enter book id to search:");
                    int bookId = readInt();
                    Book book = bookService.getRecord(bookId);
                    if (book != null) {
                        System.out.println("ID: " + book.getId() + ", Title: " + book.getTitle()
                                + ", Author: " + book.getAuthor() + ", Copies: " + book.getCopies());
                    } else {
                        System.out.println("Book not found.");
                    }
                    break;
                case 4:
                    bookService.viewRecords();
                    break;
                case 5:
                    System.out.println("Returning to main menu...");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }

        } while (choice != 5);
    }

    public void memberManagement() {
        int choice;
        UserService memberService = new UserService(scanner);

        do {
            System.out.println("Member Management");
            System.out.println("1. Add Member");
            System.out.println("2. Remove Member");
            System.out.println("3. Search Member");
            System.out.println("4. Display All Members");
            System.out.println("5. Return to Main Menu");
            System.out.print("Enter your choice: ");

            choice = readInt();

            switch (choice) {
                case 1:
                    memberService.addRecord();
                    break;
                case 2:
                    memberService.deleteRecord();
                    break;
                case 3:
                    System.out.println("Enter member id to search:");
                    int memberId = readInt();
                    User member = memberService.getRecord(memberId);
                    if (member != null) {
                        System.out.println("ID: " + member.getId() + ", Name: " + member.getName()
                                + ", Email: " + member.getEmail());
                    } else {
                        System.out.println("Member not found.");
                    }
                    break;
                case 4:
                    memberService.viewRecords();
                    break;
                case 5:
                    System.out.println("Returning to main menu...");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }

        } while (choice != 5);
    }

    public void loanManagement() {
        int choice;
        TransactionService loanService = new TransactionService(scanner);

        do {
            System.out.println("Loan Management");
            System.out.println("1. Issue Book");
            System.out.println("2. Return Book");
            System.out.println("3. Display All Loans");
            System.out.println("4. Return to Main Menu");
            System.out.print("Enter your choice: ");

            choice = readInt();

            switch (choice) {
                case 1:
                    loanService.issueBook();
                    break;
                case 2:
                    loanService.returnBook();
                    break;
                case 3:
                    loanService.viewRecords();
                    break;
                case 4:
                    System.out.println("Returning to main menu...");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }

        } while (choice != 4);
    }

    // Robust integer input (prevents crash if user types letters)
    private int readInt() {
        while (!scanner.hasNextInt()) {
            System.out.print("Please enter a number: ");
            scanner.next(); // discard invalid input
        }
        int val = scanner.nextInt();
        scanner.nextLine(); // consume leftover newline
        return val;
    }
}
