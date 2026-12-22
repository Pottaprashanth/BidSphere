package com.bidsphere.servlet;

import java.io.IOException;
import java.sql.SQLException;

import com.bidsphere.service.AuctionCancelService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/cancel-auction")
public class CancelAuctionServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private final AuctionCancelService cancelService =
            new AuctionCancelService();

    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        // 1. Check login session
        HttpSession session = request.getSession(false);

        if (session == null ||
                !(session.getAttribute("userId") instanceof Integer)) {

            response.sendRedirect(
                    request.getContextPath() + "/login.jsp");
            return;
        }

        // 2. Get seller ID from session
        int sellerId = (Integer) session.getAttribute("userId");

        try {
            // 3. Get auction ID from form
            int auctionId = Integer.parseInt(
                    request.getParameter("auctionId"));

            // 4. Cancel auction
            boolean cancelled = cancelService.cancelAuction(
                    auctionId, sellerId);

            if (cancelled) {

                // 5. Redirect after success
                response.sendRedirect(
                        request.getContextPath()
                        + "/my-auctions?cancelled=1");

            } else {

                response.sendError(
                        HttpServletResponse.SC_FORBIDDEN,
                        "This auction cannot be cancelled");
            }

        } catch (NumberFormatException e) {

            response.sendError(
                    HttpServletResponse.SC_BAD_REQUEST,
                    "Invalid auction ID");

        } catch (IllegalArgumentException e) {

            response.sendError(
                    HttpServletResponse.SC_BAD_REQUEST,
                    e.getMessage());

        } catch (SQLException e) {

            throw new ServletException(
                    "Unable to cancel auction", e);
        }
    }
}
