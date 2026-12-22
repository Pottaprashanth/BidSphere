package com.bidsphere.dao;

import java.sql.SQLException;

import com.bidsphere.model.AdminDashboard;

public interface AdminDao {

    AdminDashboard getDashboardStatistics() throws SQLException;

}