package com.bidsphere.daoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.bidsphere.dao.AdminDao;
import com.bidsphere.model.AdminDashboard;
import com.bidsphere.utility.DBConnection;

public class AdminDaoImpl implements AdminDao {

    @Override
    public AdminDashboard getDashboardStatistics()
            throws SQLException {

        AdminDashboard dashboard = new AdminDashboard();

        String userSql = """
                SELECT
                    COUNT(*) AS total_users,
                    COUNT(CASE WHEN status = 'ACTIVE'
                          THEN 1 END) AS active_users,
                    COUNT(CASE WHEN status = 'BLOCKED'
                          THEN 1 END) AS blocked_users
                FROM users
                """;

        String auctionSql = """
                SELECT
                    COUNT(*) AS total_auctions,
                    COUNT(CASE WHEN status = 'ACTIVE'
                          THEN 1 END) AS active_auctions,
                    COUNT(CASE WHEN status = 'PENDING'
                          THEN 1 END) AS pending_auctions,
                    COUNT(CASE WHEN status = 'ENDED'
                          THEN 1 END) AS ended_auctions,
                    COUNT(CASE WHEN status = 'CANCELLED'
                          THEN 1 END) AS cancelled_auctions
                FROM auctions
                """;

        String bidSql = "SELECT COUNT(*) FROM bids";

        String categorySql = "SELECT COUNT(*) FROM categories";

        try (Connection con = DBConnection.getConnection()) {

            // User statistics

            try (PreparedStatement ps = con.prepareStatement(userSql);
                 ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    dashboard.setTotalUsers(
                            rs.getInt("total_users"));

                    dashboard.setActiveUsers(
                            rs.getInt("active_users"));

                    dashboard.setBlockedUsers(
                            rs.getInt("blocked_users"));
                }
            }

            // Auction statistics

            try (PreparedStatement ps = con.prepareStatement(auctionSql);
                 ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    dashboard.setTotalAuctions(
                            rs.getInt("total_auctions"));

                    dashboard.setActiveAuctions(
                            rs.getInt("active_auctions"));

                    dashboard.setPendingAuctions(
                            rs.getInt("pending_auctions"));

                    dashboard.setEndedAuctions(
                            rs.getInt("ended_auctions"));

                    dashboard.setCancelledAuctions(
                            rs.getInt("cancelled_auctions"));
                }
            }

            // Bid statistics

            try (PreparedStatement ps = con.prepareStatement(bidSql);
                 ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    dashboard.setTotalBids(rs.getInt(1));
                }
            }

            // Category statistics

            try (PreparedStatement ps = con.prepareStatement(categorySql);
                 ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    dashboard.setTotalCategories(rs.getInt(1));
                }
            }

        } catch (ClassNotFoundException e) {

            throw new SQLException(
                    "MySQL JDBC driver not found", e);
        }

        return dashboard;
    }
}