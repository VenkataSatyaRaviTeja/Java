package service;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import dto.Book;
import dto.Transaction;
import dto.User;
import library.TransactionType;

import java.io.File;

public class FileOperations {

    // user file path
    final String userFile = "users.dat";
    // book file path
    final String bookFile = "books.dat";
    // transaction file path
    final String transactionFile = "transactions.dat";

    // in constructor create files if they don't exist
    public FileOperations() {
        try {
            // create user file if it doesn't exist
            if (!new File(userFile).exists()) {
                new File(userFile).createNewFile();
            }
            // create book file if it doesn't exist
            if (!new File(bookFile).exists()) {
                new File(bookFile).createNewFile();
            }
            // create transaction file if it doesn't exist
            if (!new File(transactionFile).exists()) {
                new File(transactionFile).createNewFile();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // method to read user file and parse list of users to List<User>
    public List<User> readUsers() {
        List<User> users = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(userFile))) {
            String line;
            while ((line = br.readLine()) != null) {
                // parse line to User object
                String[] parts = line.split(",");
                int id = Integer.parseInt(parts[0]);
                String name = parts[1];
                String email = parts[2];
                users.add(new User(id, name, email));
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return users;
    }

    // method to read book file and parse list of books to List<Book>
    public List<Book> readBooks() {
        List<Book> books = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(bookFile))) {
            String line;
            while ((line = br.readLine()) != null) {
                // parse line to Book object
                String[] parts = line.split(",");
                int id = Integer.parseInt(parts[0]);
                String title = parts[1];
                String author = parts[2];
                int copies = Integer.parseInt(parts[3]);
                books.add(new Book(id, title, author, copies));
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return books;
    }

    // method to read transaction file and parse list of transactions to
    // List<Transaction>
    public List<Transaction> readTransactions() {
        List<Transaction> transactions = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(transactionFile))) {
            String line;
            while ((line = br.readLine()) != null) {
                // parse line to Transaction object
                String[] parts = line.split(",");
                int id = Integer.parseInt(parts[0]);
                int userId = Integer.parseInt(parts[1]);
                int bookId = Integer.parseInt(parts[2]);
                String date = parts[3];
                String status = parts[4];
                transactions.add(new Transaction(id, userId, bookId, date, status));
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return transactions;
    }

    // write methods to write user
    public void writeUser(User user) {
        // append user to user file
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(userFile, true))) {
            bw.write(user.getId() + "," + user.getName() + "," + user.getEmail());
            bw.newLine();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // write method to write book
    public void writeBook(Book book) {
        // append book to book file
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(bookFile, true))) {
            bw.write(book.getId() + "," + book.getTitle() + "," + book.getAuthor() + "," + book.getCopies());
            bw.newLine();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // write method to update book details by id
    public void updateBook(Book updateBook, int id) {
        List<Book> books = readBooks();
        // empty the file and write all books with updated details for the one with the
        // given id
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(bookFile))) {
            for (Book book : books) {
                if (book.getId() == id) {
                    book.setTitle(updateBook.getTitle());
                    book.setAuthor(updateBook.getAuthor());
                    book.setCopies(updateBook.getCopies());
                }
                bw.write(book.getId() + "," + book.getTitle() + "," + book.getAuthor() + "," + book.getCopies());
                bw.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // write method to write transaction
    public void writeTransaction(Transaction transaction) {
        // append transaction to transaction file
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(transactionFile, true))) {
            bw.write(transaction.getId() + "," + transaction.getUserId() + "," + transaction.getBookId() + ","
                    + transaction.getDate() + "," + transaction.getStatus());
            bw.newLine();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // delete book from book file by id
    public void deleteBook(int id) {
        List<Book> books = readBooks();
        // empty the file and write all books except the one with the given id
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(bookFile))) {
            for (Book book : books) {
                if (book.getId() != id) {
                    bw.write(book.getId() + "," + book.getTitle() + "," + book.getAuthor() + "," + book.getCopies());
                    bw.newLine();
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // update book copies in book file by id
    public void updateBookCopies(int id, int copies) {
        List<Book> books = readBooks();
        // empty the file and write all books with updated copies for the one with the
        // given id
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(bookFile))) {
            for (Book book : books) {
                if (book.getId() == id) {
                    book.setCopies(copies);
                }
                bw.write(book.getId() + "," + book.getTitle() + "," + book.getAuthor() + "," + book.getCopies());
                bw.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // increment bookcopy method to increment copies in book file by id
    public void incrementBookCopies(int id, int increment) {
        List<Book> books = readBooks();
        // empty the file and write all books with updated copies for the one with the
        // given id
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(bookFile))) {
            for (Book book : books) {
                if (book.getId() == id) {
                    book.setCopies(book.getCopies() + increment);
                }
                bw.write(book.getId() + "," + book.getTitle() + "," + book.getAuthor() + "," + book.getCopies());
                bw.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // decrement book copies method to decrement copies in book file by id
    public void decrementBookCopies(int id, int decrement) {
        List<Book> books = readBooks();
        // empty the file and write all books with updated copies for the one with the
        // given id
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(bookFile))) {
            for (Book book : books) {
                if (book.getId() == id) {
                    book.setCopies(book.getCopies() - decrement);
                }
                bw.write(book.getId() + "," + book.getTitle() + "," + book.getAuthor() + "," + book.getCopies());
                bw.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // delete user from user file by id
    public void deleteUser(int id) {
        List<User> users = readUsers();
        // empty the file and write all users except the one with the given id
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(userFile))) {
            for (User user : users) {
                if (user.getId() != id) {
                    bw.write(user.getId() + "," + user.getName() + "," + user.getEmail());
                    bw.newLine();
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // delete transaction from transaction file by id
    public void deleteTransaction(int id) {
        List<Transaction> transactions = readTransactions();
        // empty the file and write all transactions except the one with the given id
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(transactionFile))) {
            for (Transaction transaction : transactions) {
                if (transaction.getId() != id) {
                    bw.write(transaction.getId() + "," + transaction.getUserId() + "," + transaction.getBookId() + ","
                            + transaction.getDate() + "," + transaction.getStatus());
                    bw.newLine();
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

    }

    // update transaction status in transaction file by id
    public void updateTransactionStatus(int id) {
        List<Transaction> transactions = readTransactions();
        // empty the file and write all transactions with updated status for the one
        // with the given id
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(transactionFile))) {
            for (Transaction transaction : transactions) {
                if (transaction.getId() == id) {
                    transaction.setStatus(TransactionType.RETURN.toString());
                }
                bw.write(transaction.getId() + "," + transaction.getUserId() + "," + transaction.getBookId() + ","
                        + transaction.getDate() + "," + transaction.getStatus());
                bw.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void updateUser(User user, int id) {
        List<User> users = readUsers();
        // empty the file and write all users with updated details for the one with the
        // given id
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(userFile))) {
            for (User u : users) {
                if (u.getId() == id) {
                    u.setName(user.getName());
                    u.setEmail(user.getEmail());
                }
                bw.write(u.getId() + "," + u.getName() + "," + u.getEmail());
                bw.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}