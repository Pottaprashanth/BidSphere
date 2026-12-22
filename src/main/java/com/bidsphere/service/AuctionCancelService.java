package com.bidsphere.service;

import java.sql.SQLException;

import com.bidsphere.dao.AuctionDao;
import com.bidsphere.daoimpl.AuctionDaoImpl;

public class AuctionCancelService {

    private final AuctionDao auctionDao = new AuctionDaoImpl();

    public boolean cancelAuction(int auctionId, int sellerId)
            throws SQLException {

        // Validate auction ID
        if (auctionId <= 0) {
            throw new IllegalArgumentException(
                    "Invalid auction ID");
        }

        // Validate seller ID
        if (sellerId <= 0) {
            throw new IllegalArgumentException(
                    "Invalid seller ID");
        }

        // Cancel auction through DAO
        int updatedRows = auctionDao.cancelPendingAuction(
                auctionId, sellerId);

        // true = cancelled successfully
        // false = auction cannot be cancelled
        return updatedRows == 1;
    }
}
