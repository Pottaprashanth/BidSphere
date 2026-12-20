package com.bidsphere.dao;

import java.sql.SQLException;

import com.bidsphere.model.User;

public interface UserDao {
	boolean registerUser(User u) throws SQLException, ClassNotFoundException;

	boolean isEmailExists(String email) throws SQLException, ClassNotFoundException;

	User findByEmail(String email) throws SQLException;
}
