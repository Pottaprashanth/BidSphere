package com.bidsphere.dao;

import java.sql.SQLException;
import java.util.List;

import com.bidsphere.model.Category;

public interface CategoryDao {
	   List<Category> getAllCategories() throws SQLException;

}
