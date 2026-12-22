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

        // Get search and filter values
        String keyword = request.getParameter("keyword");
        String status = request.getParameter("status");

        // Default keyword
        if (keyword == null) {
            keyword = "";
        }

        keyword = keyword.trim();

        // Default status and validation
        if (status == null ||
                !(status.equals("ACTIVE") ||
                  status.equals("PENDING") ||
                  status.equals("ENDED"))) {
            status = "ALL";
        }

        try {

            // Fetch matching auctions
            List<Auction> auctions =
                    auctionDao.searchAuctions(keyword, status);

            // Send auction list to JSP
            request.setAttribute("auctions", auctions);

            // Send search and filter values to JSP
            request.setAttribute("keyword", keyword);
            request.setAttribute("status", status);

            // Display Browse Auctions page
            request.getRequestDispatcher("/browse-auctions.jsp")
                    .forward(request, response);

        } catch (SQLException e) {

            throw new ServletException(
                    "Unable to load auctions", e);
        }
    }
}
