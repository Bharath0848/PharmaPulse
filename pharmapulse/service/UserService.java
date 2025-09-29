package com.pharmapulse.service;

import dao.UserDAO;
import model.User;

import java.util.List;

public class UserService {
    private UserDAO userDAO = new UserDAO();

    // Add user
    public boolean addUser(User user) {
        // Validate username, password, role here if needed
        return userDAO.addUser(user);
    }

    // Update user
    public boolean updateUser(User user) {
        return userDAO.updateUser(user);
    }

    // Delete user
    public boolean deleteUser(int userId) {
        return userDAO.deleteUser(userId);
    }

    // Get all users
    public List<User> getAllUsers() {
        return userDAO.getAllUsers();
    }

    // Login
    public User login(String username, String password) {
        return userDAO.login(username, password);
    }
}
