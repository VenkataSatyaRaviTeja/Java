package service;

import java.sql.Date;
import java.util.Scanner;

import dto.Book;
import dto.Transaction;
import dto.User;
import library.TransactionType;
import library.UtilityTools;

public class TransactionService {

    private final Scanner scanner;

    public TransactionService(Scanner scanner) {
        this.scanner = scanner;
    }

    // add transaction method by taking user,book objects as input
    public void addRecord(User user, Book book) {
        FileOperations fileOps = new FileOperations();
        // create transaction object with unique id
        int id = UtilityTools.generateId();
        Transaction transaction = new Transaction(id, user.getId(), book.getId(),
                new Date(System.currentTimeMillis()).toString(), TransactionType.ISSUE.toString());
        fileOps.writeTransaction(transaction);
        System.out.println("Transaction added successfully with ID: " + id);
    }

    // view transactions method to view all transactions
    public void viewRecords() {
        FileOperations fileOps = new FileOperations();
        // message if no transactions in library
        if (fileOps.readTransactions().isEmpty()) {
            System.out.println("No transactions in library.");
            return;
        }
        System.out.println("Transactions in library:");
        // read all transactions from transaction file and print them
        for (Transaction transaction : fileOps.readTransactions()) {
            System.out.println("ID: " + transaction.getId() + ", User ID: " + transaction.getUserId()
                    + ", Book ID: " + transaction.getBookId() + ", Date: " + transaction.getDate()
                    + ", Status: " + transaction.getStatus());
        }
    }

    // update transaction method to update transaction status by id and status
    public void updateRecord(int id) {
        FileOperations fileOps = new FileOperations();
        // check if transaction with given id exists
        boolean found = false;
        for (Transaction transaction : fileOps.readTransactions()) {
            if (transaction.getId() == id) {
                found = true;
                fileOps.updateTransactionStatus(id);
                System.out.println("Transaction updated successfully with ID: " + id);
                break;
            }
        }
        if (!found) {
            System.out.println("Transaction with ID " + id + " not found.");
            return;
        }

    }

    // method to issue book by taking user and book ids as input and adding
    // transaction record
    public void issueBook() {
        System.out.print("Enter user ID: ");
        int userId = scanner.nextInt();
        System.out.print("Enter book ID: ");
        int bookId = scanner.nextInt();
        // check if user and book exist in library
        FileOperations fileOps = new FileOperations();
        User user = null;
        Book book = null;
        for (User u : fileOps.readUsers()) {
            if (u.getId() == userId) {
                user = u;
                break;
            }
        }
        for (Book b : fileOps.readBooks()) {
            if (b.getId() == bookId) {
                book = b;
                break;
            }
        }
        if (user == null) {
            System.out.println("User with ID " + userId + " not found.");
            return;
        }
        if (book == null) {
            System.out.println("Book with ID " + bookId + " not found.");
            return;
        }
        // check if book is available for issue
        if (book.getCopies() <= 0) {
            System.out.println("Book with ID " + bookId + " is not available for issue.");
            return;
        }
        // add transaction record for issue
        addRecord(user, book);
        // decrement book copies after issue
        fileOps.decrementBookCopies(bookId, 1);
        System.out.println("Book issued successfully to user ID: " + userId);

    }

    // method to return book by taking transaction id as input and updating
    // transaction
    public void returnBook() {
        System.out.print("Enter transaction ID: ");
        int transactionId = scanner.nextInt();
        // check if transaction with given id exists
        FileOperations fileOps = new FileOperations();
        boolean found = false;
        for (Transaction transaction : fileOps.readTransactions()) {
            if (transaction.getId() == transactionId) {
                found = true;
                // update transaction status to return
                updateRecord(transactionId);
                // increment book copies after return
                fileOps.incrementBookCopies(transaction.getBookId(), 1);
                System.out.println("Book returned successfully for transaction ID: " + transactionId);
                break;
            }
        }
        if (!found) {
            System.out.println("Transaction with ID " + transactionId + " not found.");
            return;
        }

    }

}
