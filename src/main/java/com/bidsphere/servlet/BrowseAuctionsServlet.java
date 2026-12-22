package com.bidsphere.servlet;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import com.bidsphere.dao.AuctionDao;
import com.bidsphere.dao.CategoryDao;
import com.bidsphere.daoimpl.AuctionDaoImpl;
import com.bidsphere.daoimpl.CategoryDaoImpl;
import com.bidsphere.model.Auction;
import com.bidsphere.model.Category;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/browse-auctions")
public class BrowseAuctionsServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private AuctionDao auctionDao = new AuctionDaoImpl();

    private CategoryDao categoryDao = new CategoryDaoImpl();

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        // Get search parameters
        String keyword = request.getParameter("keyword");
        String status = request.getParameter("status");
        String category = request.getParameter("categoryId");
        String sortBy = request.getParameter("sortBy");

        // Default keyword
        if (keyword == null) {
            keyword = "";
        }

        keyword = keyword.trim();

        // Default status
        if (status == null ||
                !(status.equals("ACTIVE") ||
                  status.equals("PENDING") ||
                  status.equals("ENDED"))) {

            status = "ALL";
        }

        // Default sorting
        if (sortBy == null ||
                !(sortBy.equals("NEWEST") ||
                  sortBy.equals("OLDEST") ||
                  sortBy.equals("PRICE_ASC") ||
                  sortBy.equals("PRICE_DESC"))) {

            sortBy = "NEWEST";
        }

        // Default category
        int categoryId = 0;

        if (category != null && !category.isBlank()) {

            try {

                categoryId = Integer.parseInt(category);

                if (categoryId < 0) {
                    categoryId = 0;
                }

            } catch (NumberFormatException e) {

                categoryId = 0;
            }
        }

        try {

            // Fetch filtered and sorted auctions
            List<Auction> auctions =
                    auctionDao.searchAuctions(
                            keyword, status, categoryId, sortBy);

            // Fetch all categories
            List<Category> categories =
                    categoryDao.getAllCategories();

            // Send data to JSP
            request.setAttribute("auctions", auctions);
            request.setAttribute("categories", categories);

            // Retain selected filter values
            request.setAttribute("keyword", keyword);
            request.setAttribute("status", status);
            request.setAttribute("categoryId", categoryId);

            // Retain selected sorting option
            request.setAttribute("sortBy", sortBy);

            // Forward to JSP
            request.getRequestDispatcher("/browse-auctions.jsp")
                    .forward(request, response);

        } catch (SQLException e) {

            throw new ServletException(
                    "Unable to load auctions", e);
        }
    }
}
