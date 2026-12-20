package com.bidsphere.daoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.bidsphere.dao.ProductDao;
import com.bidsphere.model.Product;

public class ProductDaoImpl implements ProductDao {

    @Override
    public int insertProduct(Product product, Connection con)
            throws SQLException {

        String sql = "INSERT INTO products "
                   + "(name, description, image, seller_id, category_id) "
                   + "VALUES (?, ?, ?, ?, ?)";

        try (PreparedStatement ps = con.prepareStatement(
                sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, product.getName());
            ps.setString(2, product.getDescription());
            ps.setString(3, product.getImage());
            ps.setInt(4, product.getSellerId());
            ps.setInt(5, product.getCategoryId());

            int rows = ps.executeUpdate();

            if (rows == 0) {
                throw new SQLException("Product insertion failed");
            }

            try (ResultSet rs = ps.getGeneratedKeys()) {

                if (rs.next()) {
                    return rs.getInt(1);
                }

                throw new SQLException(
                    "Product inserted but ID was not returned"
                );
            }
        }
    }
}
