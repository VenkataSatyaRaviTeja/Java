package dto;

public class Transaction {
    // id,userId,bookId,date,status
    private int id;
    private int userId;
    private int bookId;
    private String date;
    private String status;

    public Transaction(int id, int userId, int bookId, String date, String status) {
        this.id = id;
        this.userId = userId;
        this.bookId = bookId;
        this.date = date;
        this.status = status;
    }

    // getters and setters
    public int getId() {
        return id;
    }

    public int getUserId() {
        return userId;
    }

    public int getBookId() {
        return bookId;
    }

    public String getDate() {
        return date;
    }

    public String getStatus() {
        return status;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public void setBookId(int bookId) {
        this.bookId = bookId;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}