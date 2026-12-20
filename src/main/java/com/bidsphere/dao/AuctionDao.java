package com.bidsphere.dao;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

import com.bidsphere.model.Auction;

public interface AuctionDao {

    int insertAuction(Auction auction, Connection con)
            throws SQLException;
    List<Auction> getAuctionsBySellerId(int sellerId)
            throws SQLException;
    List<Auction> getAllAuctions() throws SQLException;
    Auction getAuctionById(int auctionId) throws SQLException;

}
