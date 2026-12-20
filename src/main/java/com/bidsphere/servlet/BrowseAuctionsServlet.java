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

@WebServlet("/browse-auctions")
public class BrowseAuctionsServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private AuctionDao auctionDao = new AuctionDaoImpl();

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        try {

            // Fetch auctions from all sellers
            List<Auction> auctions =
                    auctionDao.getAllAuctions();

            // Send auction list to JSP
            request.setAttribute("auctions", auctions);

            // Display Browse Auctions page
            request.getRequestDispatcher("/browse-auctions.jsp")
                    .forward(request, response);

        } catch (SQLException e) {

            throw new ServletException(
                    "Unable to load auctions", e);
        }
    }
}
