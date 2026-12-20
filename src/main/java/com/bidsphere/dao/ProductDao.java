package com.bidsphere.dao;

import java.sql.Connection;
import java.sql.SQLException;

import com.bidsphere.model.Product;

public interface ProductDao {

    int insertProduct(Product product, Connection con)
            throws SQLException;

}

