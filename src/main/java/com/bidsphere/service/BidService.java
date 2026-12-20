package com.bidsphere.service;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.SQLException;
import java.time.LocalDateTime;

import com.bidsphere.dao.AuctionDao;
import com.bidsphere.dao.BidDao;
import com.bidsphere.daoimpl.AuctionDaoImpl;
import com.bidsphere.daoimpl.BidDaoImpl;
import com.bidsphere.model.Auction;
import com.bidsphere.model.Bid;
import com.bidsphere.utility.DBConnection;

public class BidService {

    private final AuctionDao auctionDao = new AuctionDaoImpl();
    private final BidDao bidDao = new BidDaoImpl();

    public int placeBid(int auctionId, int bidderId,
                        BigDecimal bidAmount)
            throws SQLException, ClassNotFoundException {

        if (auctionId <= 0 || bidderId <= 0) {
            throw new IllegalArgumentException(
                    "Invalid auction or bidder ID");
        }

        if (bidAmount == null ||
                bidAmount.compareTo(BigDecimal.ZERO) <= 0 ||
                bidAmount.scale() > 2) {

            throw new IllegalArgumentException(
                    "Enter a valid bid amount");
        }

        try (Connection con = DBConnection.getConnection()) {

            con.setAutoCommit(false);

            try {
                // Lock the auction row
                Auction auction =
                        auctionDao.getAuctionForUpdate(auctionId, con);

                if (auction.getSellerId() == bidderId) {
                    throw new IllegalArgumentException(
                            "You cannot bid on your own auction");
                }

                LocalDateTime now = LocalDateTime.now();

                if (now.isBefore(auction.getStartTime()) ||
                        !now.isBefore(auction.getEndTime())) {

                    throw new IllegalArgumentException(
                            "Auction is not active");
                }

                BigDecimal minimumBid =
                        auction.getCurrentPrice()
                               .add(auction.getMinIncrement());

                if (bidAmount.compareTo(minimumBid) < 0) {
                    throw new IllegalArgumentException(
                            "Minimum allowed bid is ₹" + minimumBid);
                }

                Bid bid = new Bid();
                bid.setAuctionId(auctionId);
                bid.setBidderId(bidderId);
                bid.setBidAmount(bidAmount);

                int bidId = bidDao.insertBid(bid, con);

                int updated =
                        auctionDao.updateCurrentPrice(
                                auctionId, bidAmount, con);

                if (updated != 1) {
                    throw new SQLException(
                            "Failed to update auction price");
                }

                con.commit();

                return bidId;

            } catch (SQLException | RuntimeException e) {

                con.rollback();
                throw e;
            }
        }
    }
}
