package com.bidsphere.service;

import java.sql.SQLException;

import com.bidsphere.dao.UserDao;
import com.bidsphere.daoimpl.UserDaoImpl;
import com.bidsphere.model.User;
import com.bidsphere.utility.PasswordUtility;

public class ChangePasswordService {

    private UserDao dao = new UserDaoImpl();

    public String changePassword(int userId,
            String currentPassword,
            String newPassword,
            String confirmPassword) throws SQLException {

        // 1. Validate user ID

        if (userId <= 0) {

            return "Invalid user ID";
        }

        // 2. Check required fields

        if (currentPassword == null ||
                newPassword == null ||
                confirmPassword == null) {

            return "All fields are required";
        }

        if (currentPassword.isEmpty() ||
                newPassword.isEmpty() ||
                confirmPassword.isEmpty()) {

            return "All fields are required";
        }

        // 3. Validate password length

        if (newPassword.length() < 8 ||
                newPassword.length() > 128) {

            return "Password must contain 8 to 128 characters";
        }

        // 4. Check confirm password

        if (!newPassword.equals(confirmPassword)) {

            return "Passwords do not match";
        }

        // 5. Check user account status

        User user = dao.getUserById(userId);

        if (user == null) {

            return "User not found";
        }

        if (!"ACTIVE".equalsIgnoreCase(user.getStatus())) {

            return "Your account is not active";
        }

        // 6. Retrieve existing password hash

        String storedHash =
                dao.getPasswordHashByUserId(userId);

        if (storedHash == null) {

            return "Unable to retrieve password";
        }

        // 7. Verify current password

        boolean passwordMatched =
                PasswordUtility.verifyPassword(
                        currentPassword, storedHash);

        if (!passwordMatched) {

            return "Current password is incorrect";
        }

        // 8. Prevent reuse of current password

        if (currentPassword.equals(newPassword)) {

            return "New password must differ from current password";
        }

        // 9. Hash new password

        String newPasswordHash =
                PasswordUtility.hashPassword(newPassword);

        // 10. Update password in database

        int rows = dao.updatePassword(
                userId, storedHash, newPasswordHash);

        if (rows > 0) {

            return "SUCCESS";
        }

        return "Password update failed. Please try again";
    }
}
