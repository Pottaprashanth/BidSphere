package com.bidsphere.daoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.bidsphere.dao.UserDao;
import com.bidsphere.model.User;
import com.bidsphere.utility.DBConnection;

public class UserDaoImpl implements UserDao {

    @Override
    public boolean registerUser(User u) throws SQLException, ClassNotFoundException {

        String sql = "insert into users(name,email,password_hash) values(?,?,?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, u.getName());
            ps.setString(2, u.getEmail());
            ps.setString(3, u.getPasswordHash());

            int n = ps.executeUpdate();

            return n > 0;
        }
    }

    @Override
    public boolean isEmailExists(String email) throws SQLException, ClassNotFoundException {

        String sql = "select id from users where email=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, email);

            try (ResultSet rs = ps.executeQuery()) {

                return rs.next();
            }
        }
    }
    

@Override
public User findByEmail(String email) throws SQLException {

    String sql = "SELECT id, name, email, password_hash, role, status "
               + "FROM users WHERE email = ?";

    try (Connection con = DBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setString(1, email);

        try (ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {

                User user = new User();

                user.setId(rs.getInt("id"));
                user.setName(rs.getString("name"));
                user.setEmail(rs.getString("email"));
                user.setPasswordHash(rs.getString("password_hash"));
                user.setRole(rs.getString("role"));
                user.setStatus(rs.getString("status"));

                return user;
            }
        }
    } catch (ClassNotFoundException e) {
	
		e.printStackTrace();
	}

    return null;
}

}