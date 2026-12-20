
package com.bidsphere.servlet;

import java.io.IOException;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.List;

import com.bidsphere.dao.CategoryDao;
import com.bidsphere.daoimpl.CategoryDaoImpl;
import com.bidsphere.model.Auction;
import com.bidsphere.model.Category;
import com.bidsphere.model.Product;
import com.bidsphere.service.AuctionService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/create-auction")
public class CreateAuctionServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private AuctionService auctionService = new AuctionService();

    private CategoryDao categoryDao = new CategoryDaoImpl();

    // Display Create Auction form
    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null ||
                !(session.getAttribute("userId") instanceof Integer)) {

            response.sendRedirect(
                    request.getContextPath() + "/login.jsp");
            return;
        }

        loadCategories(request);

        request.getRequestDispatcher("/create-auction.jsp")
                .forward(request, response);
    }

    // Process Create Auction form
    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null ||
                !(session.getAttribute("userId") instanceof Integer)) {

            response.sendRedirect(
                    request.getContextPath() + "/login.jsp");
            return;
        }

        int sellerId = (Integer) session.getAttribute("userId");

        try {

            // Read product details
            String name = request.getParameter("name");
            String description = request.getParameter("description");
            String image = request.getParameter("image");

            int categoryId = Integer.parseInt(
                    request.getParameter("categoryId"));

            // Read auction details
            BigDecimal startingPrice = new BigDecimal(
                    request.getParameter("startingPrice"));

            BigDecimal minIncrement = new BigDecimal(
                    request.getParameter("minIncrement"));

            LocalDateTime startTime = LocalDateTime.parse(
                    request.getParameter("startTime"));

            LocalDateTime endTime = LocalDateTime.parse(
                    request.getParameter("endTime"));

            // Create Product object
            Product product = new Product();

            product.setName(name);
            product.setDescription(description);
            product.setImage(image);
            product.setSellerId(sellerId);
            product.setCategoryId(categoryId);

            // Create Auction object
            Auction auction = new Auction();

            auction.setStartingPrice(startingPrice);
            auction.setMinIncrement(minIncrement);
            auction.setStartTime(startTime);
            auction.setEndTime(endTime);

            // Save product and auction
            int auctionId = auctionService.createAuction(
                    product, auction);

            request.setAttribute("success",
                    "Auction created successfully! ID: " + auctionId);

        } catch (IllegalArgumentException e) {

            request.setAttribute("error",
                    "Invalid input: " + e.getMessage());

        } catch (SQLException | ClassNotFoundException e) {

            throw new ServletException(
                    "Database error while creating auction", e);
        }

        // Reload categories for the JSP dropdown
        loadCategories(request);

        request.getRequestDispatcher("/create-auction.jsp")
                .forward(request, response);
    }

    // Fetch categories from database
    private void loadCategories(HttpServletRequest request)
            throws ServletException {

        try {

            List<Category> categories =
                    categoryDao.getAllCategories();

            request.setAttribute("categories", categories);

        } catch (SQLException e) {

            throw new ServletException(
                    "Unable to load categories", e);
        }
    }
}
