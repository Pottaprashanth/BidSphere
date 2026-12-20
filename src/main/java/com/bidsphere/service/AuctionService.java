package com.bidsphere.service;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.SQLException;
import java.time.LocalDateTime;

import com.bidsphere.dao.ProductDao;
import com.bidsphere.dao.AuctionDao;
import com.bidsphere.daoimpl.ProductDaoImpl;
import com.bidsphere.daoimpl.AuctionDaoImpl;
import com.bidsphere.model.Product;
import com.bidsphere.model.Auction;
import com.bidsphere.utility.DBConnection;

public class AuctionService {

    private ProductDao productDao = new ProductDaoImpl();
    private AuctionDao auctionDao = new AuctionDaoImpl();

    public int createAuction(Product product, Auction auction)
            throws SQLException, ClassNotFoundException {

        // Validate product
        if (product == null || auction == null) {
            throw new IllegalArgumentException("Invalid auction details");
        }

        if (product.getName() == null ||
                product.getName().isBlank()) {
            throw new IllegalArgumentException("Product name is required");
        }

        if (product.getName().length() > 100) {
            throw new IllegalArgumentException("Product name is too long");
        }

        if (product.getSellerId() <= 0 ||
                product.getCategoryId() <= 0) {
            throw new IllegalArgumentException("Invalid seller or category");
        }

        // Validate prices
        if (auction.getStartingPrice() == null ||
                auction.getStartingPrice().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException(
                    "Starting price must be greater than zero");
        }

        if (auction.getMinIncrement() == null ||
                auction.getMinIncrement().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException(
                    "Minimum increment must be greater than zero");
        }

        // Validate dates
        if (auction.getStartTime() == null ||
                auction.getEndTime() == null) {
            throw new IllegalArgumentException(
                    "Auction start and end times are required");
        }

        if (!auction.getEndTime().isAfter(auction.getStartTime())) {
            throw new IllegalArgumentException(
                    "End time must be after start time");
        }

        // Set initial auction values
        auction.setCurrentPrice(auction.getStartingPrice());

        if (auction.getStartTime().isAfter(LocalDateTime.now())) {
            auction.setStatus("PENDING");
        } else if (auction.getEndTime().isAfter(LocalDateTime.now())) {
            auction.setStatus("ACTIVE");
        } else {
            throw new IllegalArgumentException(
                    "Auction end time must be in the future");
        }

        // Insert both records in one transaction
        try (Connection con = DBConnection.getConnection()) {

            con.setAutoCommit(false);

            try {
                int productId = productDao.insertProduct(product, con);

                auction.setProductId(productId);

                int auctionId = auctionDao.insertAuction(auction, con);

                con.commit();

                return auctionId;

            } catch (SQLException | RuntimeException e) {
                try {
                    con.rollback();
                } catch (SQLException rollbackError) {
                    e.addSuppressed(rollbackError);
                }
                throw e;
            }
        }
    }
}
