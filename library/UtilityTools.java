package library;

//static class UtilityTools
public class UtilityTools {

    // method to generate id(should be 4 digits) for new book and member
    public static int generateId() {
        return (int) (Math.random() * 9000) + 1000;
    }
}