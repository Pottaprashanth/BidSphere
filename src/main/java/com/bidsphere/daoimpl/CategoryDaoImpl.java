package com.bidsphere.daoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.bidsphere.dao.CategoryDao;
import com.bidsphere.model.Category;
import com.bidsphere.utility.DBConnection;

public class CategoryDaoImpl implements CategoryDao {

	@Override
	public List<Category> getAllCategories() throws SQLException {
		List<Category> list = new ArrayList<Category>();
		String sql = "select id,category_name from categories order by id";
		try (Connection con = DBConnection.getConnection();
				PreparedStatement ps = con.prepareStatement(sql);
				ResultSet rs = ps.executeQuery()) {
			while (rs.next()) {
				Category c = new Category();
				c.setId(rs.getInt("id"));
				c.setCategoryName(rs.getString("category_name"));
				list.add(c);

			}

		} 
		catch (ClassNotFoundException e) {
		    throw new SQLException("MySQL JDBC driver not found", e);
		}

		return list;
	}

}
