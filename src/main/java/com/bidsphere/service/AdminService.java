package com.bidsphere.service;

import java.sql.SQLException;

import com.bidsphere.dao.AdminDao;
import com.bidsphere.daoimpl.AdminDaoImpl;
import com.bidsphere.model.AdminDashboard;

public class AdminService {

    private AdminDao dao = new AdminDaoImpl();

    public AdminDashboard getDashboardStatistics()
            throws SQLException {

        return dao.getDashboardStatistics();
    }
}