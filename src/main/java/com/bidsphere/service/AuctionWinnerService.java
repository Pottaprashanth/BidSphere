package com.bidsphere.service;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.bidsphere.dao.AuctionDao;
import com.bidsphere.dao.BidDao;
import com.bidsphere.daoimpl.AuctionDaoImpl;
import com.bidsphere.daoimpl.BidDaoImpl;
import com.bidsphere.model.Bid;
import com.bidsphere.utility.DBConnection;

public class AuctionWinnerService {

    private AuctionDao auctionDao = new AuctionDaoImpl();
    private BidDao bidDao = new BidDaoImpl();

    public boolean declareWinner(int auctionId)
            throws SQLException, ClassNotFoundException {

        if (auctionId <= 0) {
            throw new IllegalArgumentException("Invalid auction ID");
        }

        try (Connection con = DBConnection.getConnection()) {

            con.setAutoCommit(false);

            try {

                // Lock the auction row and verify its status.
                String sql = "SELECT status, end_time, winner_id "
                           + "FROM auctions "
                           + "WHERE id = ? FOR UPDATE";

                try (PreparedStatement ps = con.prepareStatement(sql)) {

                    ps.setInt(1, auctionId);

                    try (ResultSet rs = ps.executeQuery()) {

                        if (!rs.next()) {
                            con.rollback();
                            return false;
                        }

                        String status = rs.getString("status");

                        boolean hasEnded =
                                rs.getTimestamp("end_time")
                                  .toLocalDateTime()
                                  .isBefore(java.time.LocalDateTime.now())
                                || rs.getTimestamp("end_time")
                                  .toLocalDateTime()
                                  .isEqual(java.time.LocalDateTime.now());

                        if (!"ENDED".equals(status)
                                || !hasEnded
                                || rs.getObject("winner_id") != null) {

                            con.rollback();
                            return false;
                        }
                    }
                }

                // Retrieve highest bid using the same connection.
                Bid highestBid =
                        bidDao.getHighestBidByAuctionId(auctionId, con);

                // An auction may end without receiving bids.
                if (highestBid == null) {
                    con.commit();
                    return false;
                }

                // Save the winner.
                int updated = auctionDao.saveAuctionWinner(
                        auctionId,
                        highestBid.getBidderId(),
                        highestBid.getBidAmount(),
                        con
                );

                if (updated == 1) {
                    con.commit();
                    return true;
                }

                con.rollback();
                return false;

            } catch (SQLException | RuntimeException e) {
                con.rollback();
                throw e;
            }
        }
    }
}
