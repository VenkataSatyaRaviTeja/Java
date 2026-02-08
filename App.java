import service.LibraryService;

public class App {
    // main method to start the application
    public static void main(String[] args) {
        LibraryService library = new LibraryService();
        library.displayMainMenu();
    }
}
