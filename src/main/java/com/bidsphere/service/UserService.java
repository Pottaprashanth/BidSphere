package com.bidsphere.service;

import java.sql.SQLException;
import java.util.Locale;

import com.bidsphere.dao.UserDao;
import com.bidsphere.daoimpl.UserDaoImpl;
import com.bidsphere.model.User;
import com.bidsphere.utility.PasswordUtility;

public class UserService {

	private UserDao dao = new UserDaoImpl();

	public String registerUser(String name, String email, String password, String confirmPassword)
			throws SQLException, ClassNotFoundException {

		if (name == null || email == null || password == null || confirmPassword == null) {

			return "All fields are required";
		}

		name = name.trim();
		email = email.trim().toLowerCase(Locale.ROOT);

		if (name.isEmpty() || email.isEmpty() || password.isEmpty() || confirmPassword.isEmpty()) {

			return "All fields are required";
		}

		if (name.length() > 100) {
			return "Name is too long";
		}

		if (email.length() > 150 || !email.matches("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {

			return "Invalid email address";
		}

		if (password.length() < 8 || password.length() > 128) {

			return "Password must contain 8 to 128 characters";
		}

		if (!password.equals(confirmPassword)) {

			return "Passwords do not match";
		}

		if (dao.isEmailExists(email)) {

			return "Email already registered";
		}

		String hashedPassword = PasswordUtility.hashPassword(password);

		User u = new User();

		u.setName(name);
		u.setEmail(email);
		u.setPasswordHash(hashedPassword);

		boolean result = dao.registerUser(u);

		if (result) {
			return "SUCCESS";
		}

		return "Registration failed";
	}
	

public User loginUser(String email, String password)
        throws SQLException {

    if (email == null || email.isBlank()
            || password == null || password.isEmpty()) {
        return null;
    }

    UserDao dao = new UserDaoImpl();

    User user = dao.findByEmail(email.trim().toLowerCase());

    if (user == null) {
        return null;
    }

    boolean passwordMatched =
            PasswordUtility.verifyPassword(
                    password,
                    user.getPasswordHash()
            );

    if (!passwordMatched) {
        return null;
    }

    if (!"ACTIVE".equalsIgnoreCase(user.getStatus())) {
        return null;
    }

    return user;
}

}