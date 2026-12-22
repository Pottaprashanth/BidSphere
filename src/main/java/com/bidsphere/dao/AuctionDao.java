package com.bidsphere.dao;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

import com.bidsphere.model.Auction;

public interface AuctionDao {

	int insertAuction(Auction auction, Connection con) throws SQLException;

	List<Auction> getAuctionsBySellerId(int sellerId) throws SQLException;

	List<Auction> getAllAuctions() throws SQLException;

	Auction getAuctionById(int auctionId) throws SQLException;

	int updateCurrentPrice(int auctionId, BigDecimal newPrice, Connection con) throws SQLException;

	Auction getAuctionForUpdate(int auctionId, Connection con) throws SQLException;

	int updateAuctionStatuses() throws SQLException, ClassNotFoundException;

	int saveAuctionWinner(int auctionId, int winnerId, BigDecimal winningAmount, Connection con) throws SQLException;

	List<Integer> getEndedAuctionsWithoutWinners() throws SQLException, ClassNotFoundException;

	List<Auction> getWonAuctionsByUserId(int userId) throws SQLException, ClassNotFoundException;

	int updatePendingAuction(int auctionId, int sellerId, BigDecimal startingPrice, BigDecimal minIncrement,
			java.time.LocalDateTime startTime, java.time.LocalDateTime endTime) throws SQLException;

	int cancelPendingAuction(int auctionId, int sellerId) throws SQLException;

	List<Auction> searchAuctions(String keyword, String status,
	        int categoryId, String sortBy) throws SQLException;
}
