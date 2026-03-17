package com.profilemanagement.view;

import com.profilemanagement.controller.UserController;

import java.util.Scanner;

public class MainView {

    private final UserController userController;
    private final Scanner scanner;

    public MainView() {
        userController = new UserController();
        scanner = new Scanner(System.in);
    }

    public void startProgram() {
        int choice;

        do {
            showMenu();
            System.out.print("Enter your choice: ");

            while (!scanner.hasNextInt()) {
                System.out.println("Invalid input. Please enter a number.");
                scanner.next();
                System.out.print("Enter your choice: ");
            }

            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    addUser();
                    break;
                case 2:
                    viewAllUsers();
                    break;
                case 3:
                    viewUserById();
                    break;
                case 4:
                    System.out.println("Exiting program. Thank you!");
                    break;
                default:
                    System.out.println("Invalid choice. Please select from 1 to 4.");
            }

            System.out.println();

        } while (choice != 4);

        scanner.close();
    }

    public void showMenu() {
        System.out.println("===== Profile Management System =====");
        System.out.println("1. Add User Profile");
        System.out.println("2. View All Users");
        System.out.println("3. View My Profile (by ID)");
        System.out.println("4. Exit");
    }

    public void addUser() {
        System.out.println("\n--- Add User Profile ---");

        System.out.print("Enter name: ");
        String name = scanner.nextLine();

        System.out.print("Enter email: ");
        String email = scanner.nextLine();

        System.out.print("Enter password: ");
        String password = scanner.nextLine();

        boolean isAdded = userController.addUser(name, email, password);

        if (isAdded) {
            System.out.println("User profile added successfully.");
        } else {
            System.out.println("Failed to add user profile.");
        }
    }

    public void viewAllUsers() {
        userController.showAllUsers();
    }

    public void viewUserById() {
        System.out.print("Enter user ID: ");

        while (!scanner.hasNextInt()) {
            System.out.println("Invalid input. Please enter a valid numeric ID.");
            scanner.next();
            System.out.print("Enter user ID: ");
        }

        int id = scanner.nextInt();
        scanner.nextLine();

        userController.showUserById(id);
    }

    public static void main(String[] args) {
        MainView mainView = new MainView();
        mainView.startProgram();
    }
}