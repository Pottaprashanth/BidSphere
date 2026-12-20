package com.bidsphere.servlet;

import java.io.IOException;
import java.math.BigDecimal;
import java.sql.SQLException;

import com.bidsphere.service.BidService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/place-bid")
public class PlaceBidServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private final BidService bidService = new BidService();

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null ||
                session.getAttribute("userId") == null) {

            response.sendRedirect(
                    request.getContextPath() + "/login.jsp");
            return;
        }

        int bidderId = (Integer) session.getAttribute("userId");

        String auctionIdParam = request.getParameter("auctionId");
        String bidAmountParam = request.getParameter("bidAmount");

        int auctionId;

        try {
            auctionId = Integer.parseInt(auctionIdParam);

            if (auctionId <= 0) {
                response.sendError(
                        HttpServletResponse.SC_BAD_REQUEST,
                        "Invalid auction ID");
                return;
            }

        } catch (NumberFormatException e) {
            response.sendError(
                    HttpServletResponse.SC_BAD_REQUEST,
                    "Invalid auction ID");
            return;
        }

        try {
            BigDecimal bidAmount =
                    new BigDecimal(bidAmountParam);

            int bidId = bidService.placeBid(
                    auctionId, bidderId, bidAmount);

            response.sendRedirect(
                    request.getContextPath()
                    + "/auction-details?id=" + auctionId
                    + "&bidSuccess=1");

        } catch (IllegalArgumentException e) {

            request.getSession().setAttribute(
                    "bidError", e.getMessage());

            response.sendRedirect(
                    request.getContextPath()
                    + "/auction-details?id=" + auctionId);

        } catch (SQLException | ClassNotFoundException e) {

            throw new ServletException(
                    "Unable to place bid", e);
        }
    }
}
