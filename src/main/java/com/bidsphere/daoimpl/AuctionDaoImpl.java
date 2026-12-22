package com.bidsphere.daoimpl;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.bidsphere.dao.AuctionDao;
import com.bidsphere.model.Auction;
import com.bidsphere.utility.DBConnection;

public class AuctionDaoImpl implements AuctionDao {

    @Override
    public int insertAuction(Auction auction, Connection con)
            throws SQLException {

        String sql = "INSERT INTO auctions "
                + "(product_id, starting_price, current_price, "
                + "min_increment, start_time, end_time, status) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (PreparedStatement ps = con.prepareStatement(
                sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setInt(1, auction.getProductId());
            ps.setBigDecimal(2, auction.getStartingPrice());
            ps.setBigDecimal(3, auction.getCurrentPrice());
            ps.setBigDecimal(4, auction.getMinIncrement());
            ps.setTimestamp(5, Timestamp.valueOf(auction.getStartTime()));
            ps.setTimestamp(6, Timestamp.valueOf(auction.getEndTime()));
            ps.setString(7, auction.getStatus());

            int rows = ps.executeUpdate();

            if (rows == 0) {
                throw new SQLException("Auction insertion failed");
            }

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }

                throw new SQLException(
                        "Auction inserted but ID was not returned");
            }
        }
    }

    @Override
    public List<Auction> getAuctionsBySellerId(int sellerId)
            throws SQLException {

        List<Auction> auctions = new ArrayList<>();

        String sql = "SELECT a.*, p.name AS product_name "
                + "FROM auctions a "
                + "JOIN products p ON a.product_id = p.id "
                + "WHERE p.seller_id = ? "
                + "ORDER BY a.id DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, sellerId);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {

                    Auction auction = new Auction();

                    auction.setId(rs.getInt("id"));
                    auction.setProductId(rs.getInt("product_id"));
                    auction.setProductName(rs.getString("product_name"));
                    auction.setStartingPrice(
                            rs.getBigDecimal("starting_price"));
                    auction.setCurrentPrice(
                            rs.getBigDecimal("current_price"));
                    auction.setMinIncrement(
                            rs.getBigDecimal("min_increment"));
                    auction.setStartTime(
                            rs.getTimestamp("start_time").toLocalDateTime());
                    auction.setEndTime(
                            rs.getTimestamp("end_time").toLocalDateTime());
                    auction.setStatus(rs.getString("status"));

                    auctions.add(auction);
                }
            }

        } catch (ClassNotFoundException e) {
            throw new SQLException("MySQL JDBC driver not found", e);
        }

        return auctions;
    }

    @Override
    public List<Auction> getAllAuctions() throws SQLException {

        List<Auction> auctions = new ArrayList<>();

        String sql = "SELECT a.*, p.name AS product_name "
                + "FROM auctions a "
                + "JOIN products p ON a.product_id = p.id "
                + "ORDER BY a.id DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Auction auction = new Auction();

                auction.setId(rs.getInt("id"));
                auction.setProductId(rs.getInt("product_id"));
                auction.setProductName(rs.getString("product_name"));
                auction.setStartingPrice(
                        rs.getBigDecimal("starting_price"));
                auction.setCurrentPrice(
                        rs.getBigDecimal("current_price"));
                auction.setMinIncrement(
                        rs.getBigDecimal("min_increment"));
                auction.setStartTime(
                        rs.getTimestamp("start_time").toLocalDateTime());
                auction.setEndTime(
                        rs.getTimestamp("end_time").toLocalDateTime());
                auction.setStatus(rs.getString("status"));

                auctions.add(auction);
            }

        } catch (ClassNotFoundException e) {
            throw new SQLException("MySQL JDBC driver not found", e);
        }

        return auctions;
    }

    @Override
    public Auction getAuctionById(int auctionId)
            throws SQLException {

        String sql = "SELECT a.*, "
                + "p.name AS product_name, "
                + "p.description AS product_description, "
                + "u.name AS seller_name, "
                + "p.seller_id AS seller_id, "
                + "winner.name AS winner_name "
                + "FROM auctions a "
                + "JOIN products p ON a.product_id = p.id "
                + "JOIN users u ON p.seller_id = u.id "
                + "LEFT JOIN users winner ON a.winner_id = winner.id "
                + "WHERE a.id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, auctionId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    Auction auction = new Auction();

                    auction.setId(rs.getInt("id"));
                    auction.setProductId(rs.getInt("product_id"));
                    auction.setProductName(
                            rs.getString("product_name"));
                    auction.setProductDescription(
                            rs.getString("product_description"));
                    auction.setSellerId(rs.getInt("seller_id"));
                    auction.setSellerName(
                            rs.getString("seller_name"));

                    auction.setStartingPrice(
                            rs.getBigDecimal("starting_price"));
                    auction.setCurrentPrice(
                            rs.getBigDecimal("current_price"));
                    auction.setMinIncrement(
                            rs.getBigDecimal("min_increment"));

                    auction.setStartTime(
                            rs.getTimestamp("start_time").toLocalDateTime());
                    auction.setEndTime(
                            rs.getTimestamp("end_time").toLocalDateTime());
                    auction.setStatus(rs.getString("status"));

                    int winnerId = rs.getInt("winner_id");

                    if (!rs.wasNull()) {
                        auction.setWinnerId(winnerId);
                    }

                    auction.setWinnerName(
                            rs.getString("winner_name"));
                    auction.setWinningAmount(
                            rs.getBigDecimal("winning_amount"));

                    return auction;
                }
            }

        } catch (ClassNotFoundException e) {
            throw new SQLException("MySQL JDBC driver not found", e);
        }

        return null;
    }

    @Override
    public int updateCurrentPrice(
            int auctionId,
            BigDecimal newPrice,
            Connection con) throws SQLException {

        String sql = "UPDATE auctions "
                + "SET current_price = ? "
                + "WHERE id = ?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setBigDecimal(1, newPrice);
            ps.setInt(2, auctionId);

            return ps.executeUpdate();
        }
    }

    @Override
    public Auction getAuctionForUpdate(
            int auctionId,
            Connection con) throws SQLException {

        String sql = "SELECT a.id, a.product_id, "
                + "a.starting_price, a.current_price, "
                + "a.min_increment, a.start_time, "
                + "a.end_time, a.status, p.seller_id "
                + "FROM auctions a "
                + "JOIN products p ON a.product_id = p.id "
                + "WHERE a.id = ? FOR UPDATE";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, auctionId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    Auction auction = new Auction();

                    auction.setId(rs.getInt("id"));
                    auction.setProductId(rs.getInt("product_id"));
                    auction.setStartingPrice(
                            rs.getBigDecimal("starting_price"));
                    auction.setCurrentPrice(
                            rs.getBigDecimal("current_price"));
                    auction.setMinIncrement(
                            rs.getBigDecimal("min_increment"));
                    auction.setStartTime(
                            rs.getTimestamp("start_time").toLocalDateTime());
                    auction.setEndTime(
                            rs.getTimestamp("end_time").toLocalDateTime());
                    auction.setStatus(rs.getString("status"));
                    auction.setSellerId(rs.getInt("seller_id"));

                    return auction;
                }
            }
        }

        return null;
    }

    @Override
    public int updateAuctionStatuses()
            throws SQLException, ClassNotFoundException {

        String sql = "UPDATE auctions "
                + "SET status = CASE "
                + "WHEN NOW() < start_time THEN 'PENDING' "
                + "WHEN NOW() >= end_time THEN 'ENDED' "
                + "ELSE 'ACTIVE' END "
                + "WHERE status IN ('PENDING', 'ACTIVE', 'ENDED') "
                + "AND status <> CASE "
                + "WHEN NOW() < start_time THEN 'PENDING' "
                + "WHEN NOW() >= end_time THEN 'ENDED' "
                + "ELSE 'ACTIVE' END";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            return ps.executeUpdate();
        }
    }

    @Override
    public int saveAuctionWinner(
            int auctionId,
            int winnerId,
            BigDecimal winningAmount,
            Connection con) throws SQLException {

        String sql = "UPDATE auctions "
                + "SET winner_id = ?, winning_amount = ? "
                + "WHERE id = ? "
                + "AND status = 'ENDED' "
                + "AND end_time <= NOW() "
                + "AND winner_id IS NULL";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, winnerId);
            ps.setBigDecimal(2, winningAmount);
            ps.setInt(3, auctionId);

            return ps.executeUpdate();
        }
    }

    @Override
    public List<Integer> getEndedAuctionsWithoutWinners()
            throws SQLException, ClassNotFoundException {

        List<Integer> auctionIds = new ArrayList<>();

        String sql = "SELECT a.id "
                + "FROM auctions a "
                + "WHERE a.status = 'ENDED' "
                + "AND a.end_time <= NOW() "
                + "AND a.winner_id IS NULL "
                + "AND EXISTS ("
                + "SELECT 1 FROM bids b "
                + "WHERE b.auction_id = a.id"
                + ")";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                auctionIds.add(rs.getInt("id"));
            }
        }

        return auctionIds;
    }

    @Override
    public List<Auction> getWonAuctionsByUserId(int userId)
            throws SQLException, ClassNotFoundException {

        List<Auction> wonAuctions = new ArrayList<>();

        String sql = "SELECT a.id, a.product_id, "
                + "a.starting_price, a.current_price, "
                + "a.min_increment, a.start_time, "
                + "a.end_time, a.status, "
                + "a.winner_id, a.winning_amount, "
                + "p.name AS product_name, "
                + "p.description AS product_description, "
                + "u.name AS seller_name "
                + "FROM auctions a "
                + "JOIN products p ON a.product_id = p.id "
                + "JOIN users u ON p.seller_id = u.id "
                + "WHERE a.winner_id = ? "
                + "AND a.status = 'ENDED' "
                + "ORDER BY a.end_time DESC, a.id DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    Auction auction = new Auction();

                    auction.setId(rs.getInt("id"));
                    auction.setProductId(rs.getInt("product_id"));
                    auction.setProductName(
                            rs.getString("product_name"));
                    auction.setProductDescription(
                            rs.getString("product_description"));
                    auction.setSellerName(
                            rs.getString("seller_name"));

                    auction.setStartingPrice(
                            rs.getBigDecimal("starting_price"));
                    auction.setCurrentPrice(
                            rs.getBigDecimal("current_price"));
                    auction.setMinIncrement(
                            rs.getBigDecimal("min_increment"));

                    auction.setStartTime(
                            rs.getTimestamp("start_time").toLocalDateTime());
                    auction.setEndTime(
                            rs.getTimestamp("end_time").toLocalDateTime());
                    auction.setStatus(rs.getString("status"));

                    auction.setWinnerId(rs.getInt("winner_id"));
                    auction.setWinningAmount(
                            rs.getBigDecimal("winning_amount"));

                    wonAuctions.add(auction);
                }
            }
        }

        return wonAuctions;
    }

    @Override
    public int updatePendingAuction(
            int auctionId,
            int sellerId,
            BigDecimal startingPrice,
            BigDecimal minIncrement,
            LocalDateTime startTime,
            LocalDateTime endTime) throws SQLException {

        String sql = """
                UPDATE auctions a
                JOIN products p ON a.product_id = p.id
                SET a.starting_price = ?,
                    a.current_price = ?,
                    a.min_increment = ?,
                    a.start_time = ?,
                    a.end_time = ?
                WHERE a.id = ?
                  AND p.seller_id = ?
                  AND a.status = 'PENDING'
                  AND a.start_time > NOW()
                  AND NOT EXISTS (
                      SELECT 1
                      FROM bids b
                      WHERE b.auction_id = a.id
                  )
                """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setBigDecimal(1, startingPrice);
            ps.setBigDecimal(2, startingPrice);
            ps.setBigDecimal(3, minIncrement);
            ps.setTimestamp(4, Timestamp.valueOf(startTime));
            ps.setTimestamp(5, Timestamp.valueOf(endTime));
            ps.setInt(6, auctionId);
            ps.setInt(7, sellerId);

            return ps.executeUpdate();

        } catch (ClassNotFoundException e) {
            throw new SQLException("MySQL JDBC driver not found", e);
        }
    }

	@Override
	public int cancelPendingAuction(int auctionId, int sellerId) throws SQLException {
		 String sql = """
			        UPDATE auctions a
			        JOIN products p ON a.product_id = p.id
			        SET a.status = 'CANCELLED'
			        WHERE a.id = ?
			          AND p.seller_id = ?
			          AND a.status = 'PENDING'
			          AND a.start_time > NOW()
			          AND NOT EXISTS (
			              SELECT 1
			              FROM bids b
			              WHERE b.auction_id = a.id
			          )
			        """;

			    try (Connection con = DBConnection.getConnection();
			         PreparedStatement ps = con.prepareStatement(sql)) {

			        ps.setInt(1, auctionId);
			        ps.setInt(2, sellerId);

			        return ps.executeUpdate();

			    } catch (ClassNotFoundException e) {
			        throw new SQLException("MySQL JDBC driver not found", e);
			    }
	}



@Override
public List<Auction> searchAuctions(String keyword, String status,
        int categoryId, String sortBy) throws SQLException {

    List<Auction> auctions = new ArrayList<>();

    // Default sorting
    String orderBy = "a.id DESC";

    // Select sorting condition
    if ("PRICE_ASC".equals(sortBy)) {

        orderBy = "a.current_price ASC, a.id DESC";

    } else if ("PRICE_DESC".equals(sortBy)) {

        orderBy = "a.current_price DESC, a.id DESC";

    } else if ("OLDEST".equals(sortBy)) {

        orderBy = "a.id ASC";
    }

    String sql = """
            SELECT a.*, p.name AS product_name,
                   p.description AS product_description
            FROM auctions a
            JOIN products p ON a.product_id = p.id
            WHERE p.name LIKE ?
              AND (? = 'ALL' OR a.status = ?)
              AND (? = 0 OR p.category_id = ?)
              AND a.status <> 'CANCELLED'
            ORDER BY
            """ + orderBy;

    try (Connection con = DBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setString(1, "%" + keyword + "%");
        ps.setString(2, status);
        ps.setString(3, status);
        ps.setInt(4, categoryId);
        ps.setInt(5, categoryId);

        try (ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Auction auction = new Auction();

                auction.setId(rs.getInt("id"));

                auction.setProductId(rs.getInt("product_id"));

                auction.setProductName(
                        rs.getString("product_name"));

                auction.setProductDescription(
                        rs.getString("product_description"));

                auction.setStartingPrice(
                        rs.getBigDecimal("starting_price"));

                auction.setCurrentPrice(
                        rs.getBigDecimal("current_price"));

                auction.setMinIncrement(
                        rs.getBigDecimal("min_increment"));

                auction.setStartTime(
                        rs.getTimestamp("start_time")
                          .toLocalDateTime());

                auction.setEndTime(
                        rs.getTimestamp("end_time")
                          .toLocalDateTime());

                auction.setStatus(rs.getString("status"));

                auctions.add(auction);
            }
        }

    } catch (ClassNotFoundException e) {

        throw new SQLException(
                "MySQL JDBC driver not found", e);
    }

    return auctions;
}


}
