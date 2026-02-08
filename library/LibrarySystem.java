package library;

public interface LibrarySystem<T> {
    void addRecord();

    void viewRecords();

    void updateRecord();

    void deleteRecord();

    T getRecord(int id);
}
