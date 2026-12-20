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
}