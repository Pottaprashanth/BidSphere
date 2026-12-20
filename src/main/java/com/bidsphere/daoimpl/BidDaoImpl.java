package com.bidsphere.daoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.bidsphere.dao.BidDao;
import com.bidsphere.model.Bid;
import com.bidsphere.utility.DBConnection;

public class BidDaoImpl implements BidDao {

    @Override
    public int insertBid(Bid bid, Connection con)
            throws SQLException {

        String sql = "INSERT INTO bids "
                   + "(auction_id, bidder_id, bid_amount) "
                   + "VALUES (?, ?, ?)";

        try (PreparedStatement ps = con.prepareStatement(
                sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setInt(1, bid.getAuctionId());
            ps.setInt(2, bid.getBidderId());
            ps.setBigDecimal(3, bid.getBidAmount());

            int rows = ps.executeUpdate();

            if (rows == 0) {
                throw new SQLException("Bid insertion failed");
            }

            try (ResultSet rs = ps.getGeneratedKeys()) {

                if (rs.next()) {
                    return rs.getInt(1);
                }

                throw new SQLException(
                        "Bid inserted but ID was not returned");
            }
        }
    }

	@Override
	public List<Bid> getBidsByAuctionId(int auctionId) throws SQLException, ClassNotFoundException {
		  List<Bid> bids = new ArrayList<>();

		    String sql = "SELECT id, auction_id, bidder_id, "
		               + "bid_amount, bid_time "
		               + "FROM bids "
		               + "WHERE auction_id = ? "
		               + "ORDER BY bid_amount DESC, bid_time DESC, id DESC";

		    try (Connection con = DBConnection.getConnection();
		         PreparedStatement ps = con.prepareStatement(sql)) {

		        ps.setInt(1, auctionId);

		        try (ResultSet rs = ps.executeQuery()) {

		            while (rs.next()) {

		                Bid bid = new Bid();

		                bid.setId(rs.getInt("id"));
		                bid.setAuctionId(rs.getInt("auction_id"));
		                bid.setBidderId(rs.getInt("bidder_id"));
		                bid.setBidAmount(rs.getBigDecimal("bid_amount"));

		                if (rs.getTimestamp("bid_time") != null) {
		                    bid.setBidTime(
		                        rs.getTimestamp("bid_time").toLocalDateTime()
		                    );
		                }

		                bids.add(bid);
		            }
		        }
		    }

		    return bids;
	}
}
