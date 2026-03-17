package com.profilemanagement.controller;

import com.profilemanagement.dao.UserDAO;
import com.profilemanagement.model.User;

import java.util.List;

public class UserController {

    private final UserDAO userDAO;

    public UserController() {
        userDAO = new UserDAO();
    }

    public boolean addUser(String name, String email, String password) {
        User user = new User(name, email, password);
        return userDAO.insertUser(user);
    }

    public void showAllUsers() {
        List<User> users = userDAO.getAllUsers();

        if (users.isEmpty()) {
            System.out.println("No user profiles found.");
        } else {
            System.out.println("\n--- All User Profiles ---");
            for (User user : users) {
                System.out.println(user);
            }
        }
    }

    public void showUserById(int id) {
        User user = userDAO.getUserById(id);

        if (user == null) {
            System.out.println("User profile not found for ID: " + id);
        } else {
            System.out.println("\n--- My Profile ---");
            System.out.println(user);
        }
    }
}