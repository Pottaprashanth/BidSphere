package com.bidsphere.daoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.bidsphere.dao.UserDao;
import com.bidsphere.model.User;
import com.bidsphere.utility.DBConnection;

public class UserDaoImpl implements UserDao {

    // 1. Register User

    @Override
    public boolean registerUser(User u)
            throws SQLException, ClassNotFoundException {

        String sql = "INSERT INTO users(name,email,password_hash) "
                   + "VALUES(?,?,?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, u.getName());
            ps.setString(2, u.getEmail());
            ps.setString(3, u.getPasswordHash());

            int n = ps.executeUpdate();

            return n > 0;
        }
    }

    // 2. Check Email Exists

    @Override
    public boolean isEmailExists(String email)
            throws SQLException, ClassNotFoundException {

        String sql = "SELECT id FROM users WHERE email = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, email);

            try (ResultSet rs = ps.executeQuery()) {

                return rs.next();
            }
        }
    }

    // 3. Find User By Email

    @Override
    public User findByEmail(String email) throws SQLException {

        String sql = "SELECT id, name, email, password_hash, "
                   + "role, status FROM users WHERE email = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, email);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    User user = new User();

                    user.setId(rs.getInt("id"));
                    user.setName(rs.getString("name"));
                    user.setEmail(rs.getString("email"));
                    user.setPasswordHash(
                            rs.getString("password_hash"));
                    user.setRole(rs.getString("role"));
                    user.setStatus(rs.getString("status"));

                    return user;
                }
            }

        } catch (ClassNotFoundException e) {

            throw new SQLException(
                    "MySQL JDBC driver not found", e);
        }

        return null;
    }

    // 4. Get User Profile By ID

    @Override
    public User getUserById(int userId) throws SQLException {

        String sql = "SELECT id, name, email, role, status "
                   + "FROM users WHERE id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    User user = new User();

                    user.setId(rs.getInt("id"));
                    user.setName(rs.getString("name"));
                    user.setEmail(rs.getString("email"));
                    user.setRole(rs.getString("role"));
                    user.setStatus(rs.getString("status"));

                    return user;
                }
            }

        } catch (ClassNotFoundException e) {

            throw new SQLException(
                    "MySQL JDBC driver not found", e);
        }

        return null;
    }

    // 5. Check Duplicate Email During Profile Update

    @Override
    public boolean existsByEmailAndIdNot(String email,
            int userId) throws SQLException {

        String sql = "SELECT id FROM users "
                   + "WHERE email = ? AND id <> ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, email);
            ps.setInt(2, userId);

            try (ResultSet rs = ps.executeQuery()) {

                return rs.next();
            }

        } catch (ClassNotFoundException e) {

            throw new SQLException(
                    "MySQL JDBC driver not found", e);
        }
    }

    // 6. Update User Profile

    @Override
    public int updateUserProfile(int userId, String name,
            String email) throws SQLException {

        String sql = "UPDATE users SET name = ?, email = ? "
                   + "WHERE id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, name);
            ps.setString(2, email);
            ps.setInt(3, userId);

            return ps.executeUpdate();

        } catch (ClassNotFoundException e) {

            throw new SQLException(
                    "MySQL JDBC driver not found", e);
        }
    }

	@Override
	public String getPasswordHashByUserId(int userId) throws SQLException {
		 String sql = "SELECT password_hash FROM users WHERE id = ?";

		    try (Connection con = DBConnection.getConnection();
		         PreparedStatement ps = con.prepareStatement(sql)) {

		        ps.setInt(1, userId);

		        try (ResultSet rs = ps.executeQuery()) {

		            if (rs.next()) {

		                return rs.getString("password_hash");
		            }
		        }

		    } catch (ClassNotFoundException e) {

		        throw new SQLException("MySQL JDBC driver not found", e);
		    }

		    return null;
	}

	@Override
	public int updatePassword(int userId, String oldPasswordHash, String newPasswordHash) throws SQLException {
	    String sql = "UPDATE users SET password_hash = ? "
	               + "WHERE id = ? AND BINARY password_hash = ?";

	    try (Connection con = DBConnection.getConnection();
	         PreparedStatement ps = con.prepareStatement(sql)) {

	        ps.setString(1, newPasswordHash);
	        ps.setInt(2, userId);
	        ps.setString(3, oldPasswordHash);

	        return ps.executeUpdate();

	    } catch (ClassNotFoundException e) {

	        throw new SQLException("MySQL JDBC driver not found", e);
	    }
	}
}
