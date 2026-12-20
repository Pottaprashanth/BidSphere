package com.bidsphere.service;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.time.LocalDateTime;

import com.bidsphere.dao.AuctionDao;
import com.bidsphere.daoimpl.AuctionDaoImpl;

public class AuctionEditService {

    private final AuctionDao auctionDao = new AuctionDaoImpl();

    public boolean updateAuction(
            int auctionId,
            int sellerId,
            BigDecimal startingPrice,
            BigDecimal minIncrement,
            LocalDateTime startTime,
            LocalDateTime endTime) throws SQLException {

        // 1. Validate auction and seller IDs
        if (auctionId <= 0 || sellerId <= 0) {
            throw new IllegalArgumentException(
                    "Invalid auction or seller ID");
        }

        // 2. Validate starting price
        if (startingPrice == null ||
                startingPrice.compareTo(BigDecimal.ZERO) <= 0) {

            throw new IllegalArgumentException(
                    "Starting price must be greater than zero");
        }

        // 3. Validate minimum increment
        if (minIncrement == null ||
                minIncrement.compareTo(BigDecimal.ZERO) <= 0) {

            throw new IllegalArgumentException(
                    "Minimum increment must be greater than zero");
        }

        // 4. Validate decimal precision
        if (startingPrice.scale() > 2 ||
                minIncrement.scale() > 2 ||
                startingPrice.precision() -
                    startingPrice.scale() > 8 ||
                minIncrement.precision() -
                    minIncrement.scale() > 8) {

            throw new IllegalArgumentException(
                    "Prices must fit DECIMAL(10,2)");
        }

        // 5. Validate dates
        if (startTime == null || endTime == null) {
            throw new IllegalArgumentException(
                    "Start and end times are required");
        }

        if (!startTime.isAfter(LocalDateTime.now())) {
            throw new IllegalArgumentException(
                    "Start time must be in the future");
        }

        if (!endTime.isAfter(startTime)) {
            throw new IllegalArgumentException(
                    "End time must be after start time");
        }

        // 6. Update through DAO
        int updatedRows = auctionDao.updatePendingAuction(
                auctionId,
                sellerId,
                startingPrice,
                minIncrement,
                startTime,
                endTime
        );

        return updatedRows == 1;
    }
}
