package com.bidsphere.service;

import java.sql.SQLException;

import com.bidsphere.dao.UserDao;
import com.bidsphere.daoimpl.UserDaoImpl;
import com.bidsphere.model.User;

public class UserProfileService {

    private UserDao userDao = new UserDaoImpl();

    // Get user profile
    public User getUserProfile(int userId) throws SQLException {

        if (userId <= 0) {

            throw new IllegalArgumentException("Invalid user ID");
        }

        return userDao.getUserById(userId);
    }

    // Update user profile
    public boolean updateProfile(int userId, String name,
            String email) throws SQLException {

        if (userId <= 0) {

            throw new IllegalArgumentException("Invalid user ID");
        }

        // Validate name
        if (name == null || name.isBlank()) {

            throw new IllegalArgumentException("Name is required");
        }

        name = name.trim();

        if (name.length() > 100) {

            throw new IllegalArgumentException(
                    "Name must not exceed 100 characters");
        }

        // Validate email
        if (email == null || email.isBlank()) {

            throw new IllegalArgumentException("Email is required");
        }

        email = email.trim();

        if (email.length() > 150) {

            throw new IllegalArgumentException(
                    "Email must not exceed 150 characters");
        }

        if (!email.matches("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$")) {

            throw new IllegalArgumentException(
                    "Enter a valid email address");
        }

        // Check duplicate email
        if (userDao.existsByEmailAndIdNot(email, userId)) {

            throw new IllegalArgumentException(
                    "Email already exists");
        }

        // Update profile
        int rows = userDao.updateUserProfile(userId, name, email);

        return rows > 0;
    }
}
