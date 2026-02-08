package service;

import java.util.Scanner;

import dto.Book;
import library.LibrarySystem;
import library.UtilityTools;

public class BookService implements LibrarySystem<Book> {
    private final Scanner scanner;

    public BookService(Scanner scanner) {
        this.scanner = scanner;
    }

    // addBook method to add book to library
    @Override
    public void addRecord() {
        // book id should be unique and auto incremented, so we can read the last book
        // id from book file and increment it by 1
        FileOperations fileOps = new FileOperations();
        int id = UtilityTools.generateId();
        System.out.println("Enter book title:");
        String title = scanner.nextLine();
        System.out.println("Enter book author:");
        String author = scanner.nextLine();
        System.out.println("Enter number of copies:");
        int copies = scanner.nextInt();
        Book book = new Book(id, title, author, copies);
        fileOps.writeBook(book);
        System.out.println("Book added successfully with ID: " + id);
    }

    // removeBook method to remove book from library
    @Override
    public void deleteRecord() {
        System.out.println("Enter book id to remove:");
        int id = Integer.parseInt(scanner.nextLine());
        FileOperations fileOps = new FileOperations();
        fileOps.deleteBook(id);
        System.out.println("Book removed successfully with ID: " + id);
    }

    // viewBooks method to view all books in library
    @Override
    public void viewRecords() {
        FileOperations fileOps = new FileOperations();
        // message if no books in library
        if (fileOps.readBooks().isEmpty()) {
            System.out.println("No books in library.");
            return;
        }
        System.out.println("Books in library:");
        // read all books from book file and print them
        for (Book book : fileOps.readBooks()) {
            System.out.println("ID: " + book.getId() + ", Title: " + book.getTitle() + ", Author: " + book.getAuthor()
                    + ", Copies: " + book.getCopies());
        }

    }

    // getBook method to get book details by id
    @Override
    public Book getRecord(int id) {
        FileOperations fileOps = new FileOperations();
        for (Book book : fileOps.readBooks()) {
            if (book.getId() == id) {
                return book;
            }
        }
        return null;
    }

    // updateBook method to update book details by id
    @Override
    public void updateRecord() {
        System.out.println("Enter book id to update:");
        int id = Integer.parseInt(scanner.nextLine());
        FileOperations fileOps = new FileOperations();
        // read all books from book file and find book with given id
        for (Book book : fileOps.readBooks()) {
            if (book.getId() == id) {
                System.out.println("Enter new book title:");
                String title = scanner.nextLine();
                System.out.println("Enter new book author:");
                String author = scanner.nextLine();
                System.out.println("Enter new number of copies:");
                int copies = Integer.parseInt(scanner.nextLine());
                book.setTitle(title);
                book.setAuthor(author);
                book.setCopies(copies);
                fileOps.updateBook(book, id);
                System.out.println("Book updated successfully with ID: " + id);
                return;
            }
        }
        System.out.println("Book not found.");
    }

}
