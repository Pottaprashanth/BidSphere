package com.bidsphere.dao;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

import com.bidsphere.model.Bid;

public interface BidDao {

	int insertBid(Bid bid, Connection con) throws SQLException;

	List<Bid> getBidsByAuctionId(int auctionId) throws SQLException, ClassNotFoundException;

	List<Bid> getBidsByBidderId(int bidderId) throws SQLException, ClassNotFoundException;

	Bid getHighestBidByAuctionId(int auctionId) throws SQLException, ClassNotFoundException;
	
	Bid getHighestBidByAuctionId(int auctionId, Connection con)
	        throws SQLException;
	
}
