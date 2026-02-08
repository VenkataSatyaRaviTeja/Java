package service;

import java.util.Scanner;

import dto.User;
import library.LibrarySystem;
import library.UtilityTools;

public class UserService implements LibrarySystem<User> {

    private final Scanner scanner;

    public UserService(Scanner scanner) {
        this.scanner = scanner;
    }

    // add user method to add user to library
    @Override
    public void addRecord() {
        // read user info from user
        System.out.println("Enter user name:");
        String name = scanner.nextLine();
        System.out.println("Enter user email:");
        String email = scanner.nextLine();
        // user id should be unique and auto incremented, so we can read the last user
        // id from user file and increment it by 1
        FileOperations fileOps = new FileOperations();
        int id = UtilityTools.generateId();
        User user = new User(id, name, email);
        fileOps.writeUser(user);
        System.out.println("User added successfully with ID: " + id);
    }

    // view users method to view all users in library
    @Override
    public void viewRecords() {
        FileOperations fileOps = new FileOperations();
        // message if no users in library
        if (fileOps.readUsers().isEmpty()) {
            System.out.println("No users in library.");
            return;
        }
        System.out.println("Users in library:");
        // read all users from user file and print them
        for (User user : fileOps.readUsers()) {
            System.out.println("ID: " + user.getId() + ", Name: " + user.getName() + ", Email: " + user.getEmail());
        }
    }

    // remove user method to remove user from library by id
    @Override
    public void deleteRecord() {
        System.out.println("Enter user id to remove:");
        int id = Integer.parseInt(scanner.nextLine());
        FileOperations fileOps = new FileOperations();
        // read all users from user file and find user with given id
        for (User user : fileOps.readUsers()) {
            if (user.getId() == id) {
                fileOps.deleteUser(id);
                System.out.println("User removed successfully with ID: " + id);
                return;
            }
        }
        System.out.println("User not found.");
    }

    // get user method to get user details by id
    @Override
    public User getRecord(int id) {
        FileOperations fileOps = new FileOperations();
        for (User user : fileOps.readUsers()) {
            if (user.getId() == id) {
                return user;
            }
        }
        return null;
    }

    // update user method to update user details by id
    @Override
    public void updateRecord() {

        System.out.println("Enter user id to update:");
        int id = Integer.parseInt(scanner.nextLine());
        FileOperations fileOps = new FileOperations();
        // read all users from user file and find user with given id
        for (User user : fileOps.readUsers()) {
            if (user.getId() == id) {
                System.out.println("Enter new user name:");
                String name = scanner.nextLine();
                System.out.println("Enter new user email:");
                String email = scanner.nextLine();
                user.setName(name);
                user.setEmail(email);
                fileOps.updateUser(user, id);
                System.out.println("User updated successfully with ID: " + id);
                return;
            }
        }
        System.out.println("User not found.");
    }
}
