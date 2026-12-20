package com.bidsphere.servlet;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import com.bidsphere.dao.AuctionDao;
import com.bidsphere.dao.BidDao;
import com.bidsphere.daoimpl.AuctionDaoImpl;
import com.bidsphere.daoimpl.BidDaoImpl;
import com.bidsphere.model.Auction;
import com.bidsphere.model.Bid;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/auction-details")
public class AuctionDetailsServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private AuctionDao auctionDao = new AuctionDaoImpl();
    private final BidDao bidDao = new BidDaoImpl();
    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        String id = request.getParameter("id");

        if (id == null || id.isBlank()) {
            response.sendError(
                    HttpServletResponse.SC_BAD_REQUEST,
                    "Auction ID is required");
            return;
        }

        try {
            int auctionId = Integer.parseInt(id);

            if (auctionId <= 0) {
                response.sendError(
                        HttpServletResponse.SC_BAD_REQUEST,
                        "Invalid auction ID");
                return;
            }

            Auction auction = auctionDao.getAuctionById(auctionId);
            try {
                List<Bid> bidHistory =
                        bidDao.getBidsByAuctionId(auctionId);

                request.setAttribute("bidHistory", bidHistory);

            } catch (SQLException | ClassNotFoundException e) {
                throw new ServletException(
                        "Unable to load bid history", e);
            }
            if (auction == null) {
                response.sendError(
                        HttpServletResponse.SC_NOT_FOUND,
                        "Auction not found");
                return;
            }

            request.setAttribute("auction", auction);

            request.getRequestDispatcher("/auction-details.jsp")
                   .forward(request, response);

        } catch (NumberFormatException e) {

            response.sendError(
                    HttpServletResponse.SC_BAD_REQUEST,
                    "Auction ID must be a number");

        } catch (SQLException e) {

            throw new ServletException(
                    "Unable to retrieve auction details", e);
        }
    }
}
