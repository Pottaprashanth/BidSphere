package com.bidsphere.servlet;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import com.bidsphere.dao.BidDao;
import com.bidsphere.daoimpl.BidDaoImpl;
import com.bidsphere.model.Bid;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/my-bids")
public class MyBidsServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private final BidDao bidDao = new BidDaoImpl();

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        // Step 1: Check login session
        HttpSession session = request.getSession(false);

        if (session == null ||
                !(session.getAttribute("userId") instanceof Integer)) {

            response.sendRedirect(
                    request.getContextPath() + "/login.jsp");
            return;
        }

        // Step 2: Get logged-in user ID
        int bidderId = (Integer) session.getAttribute("userId");

        try {

            // Step 3: Fetch bids from database
            List<Bid> myBids =
                    bidDao.getBidsByBidderId(bidderId);

            // Step 4: Send data to JSP
            request.setAttribute("myBids", myBids);

            // Step 5: Forward to JSP
            request.getRequestDispatcher("/my-bids.jsp")
                   .forward(request, response);

        } catch (SQLException | ClassNotFoundException e) {

            throw new ServletException(
                    "Unable to load your bids", e);
        }
    }
}
