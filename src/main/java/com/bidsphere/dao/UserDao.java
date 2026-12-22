package com.bidsphere.dao;

import java.sql.SQLException;

import com.bidsphere.model.User;

public interface UserDao {
	boolean registerUser(User u) throws SQLException, ClassNotFoundException;

	boolean isEmailExists(String email) throws SQLException, ClassNotFoundException;

	User findByEmail(String email) throws SQLException;

	User getUserById(int userId) throws SQLException;

	boolean existsByEmailAndIdNot(String email, int userId) throws SQLException;

	int updateUserProfile(int userId, String name, String email) throws SQLException;

	String getPasswordHashByUserId(int userId) throws SQLException;

	int updatePassword(int userId, String oldPasswordHash, String newPasswordHash) throws SQLException;
}
