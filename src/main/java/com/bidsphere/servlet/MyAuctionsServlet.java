package com.bidsphere.servlet;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import com.bidsphere.dao.AuctionDao;
import com.bidsphere.daoimpl.AuctionDaoImpl;
import com.bidsphere.model.Auction;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/my-auctions")
public class MyAuctionsServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private AuctionDao auctionDao = new AuctionDaoImpl();

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        // Check login session
        HttpSession session = request.getSession(false);

        if (session == null ||
                !(session.getAttribute("userId") instanceof Integer)) {

            response.sendRedirect(
                    request.getContextPath() + "/login.jsp");
            return;
        }

        // Get logged-in seller ID
        int sellerId = (Integer) session.getAttribute("userId");

        try {

            // Fetch seller's auctions
            List<Auction> auctions =
                    auctionDao.getAuctionsBySellerId(sellerId);

            // Send auctions to JSP
            request.setAttribute("auctions", auctions);

            request.getRequestDispatcher("/my-auctions.jsp")
                    .forward(request, response);

        } catch (SQLException e) {

            throw new ServletException(
                    "Unable to load your auctions", e);
        }
    }
}
