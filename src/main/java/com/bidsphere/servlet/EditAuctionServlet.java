package com.bidsphere.servlet;

import java.io.IOException;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.time.format.DateTimeParseException;

import com.bidsphere.dao.AuctionDao;
import com.bidsphere.daoimpl.AuctionDaoImpl;
import com.bidsphere.model.Auction;
import com.bidsphere.service.AuctionEditService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/edit-auction")
public class EditAuctionServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private final AuctionDao auctionDao = new AuctionDaoImpl();
    private final AuctionEditService editService =
            new AuctionEditService();

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        Integer sellerId = getLoggedInUserId(request);

        if (sellerId == null) {
            response.sendRedirect(
                    request.getContextPath() + "/login.jsp");
            return;
        }

        try {
            int auctionId = Integer.parseInt(
                    request.getParameter("id"));

            Auction auction = auctionDao.getAuctionById(auctionId);

            if (auction == null ||
                    auction.getSellerId() != sellerId ||
                    !"PENDING".equals(auction.getStatus()) ||
                    !auction.getStartTime().isAfter(
                            LocalDateTime.now())) {

                response.sendError(
                        HttpServletResponse.SC_FORBIDDEN,
                        "This auction cannot be edited");
                return;
            }

            request.setAttribute("auction", auction);

            request.getRequestDispatcher("/edit-auction.jsp")
                   .forward(request, response);

        } catch (NumberFormatException e) {
            response.sendError(
                    HttpServletResponse.SC_BAD_REQUEST,
                    "Invalid auction ID");

        } catch (SQLException e) {
            throw new ServletException(
                    "Unable to load auction", e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        Integer sellerId = getLoggedInUserId(request);

        if (sellerId == null) {
            response.sendRedirect(
                    request.getContextPath() + "/login.jsp");
            return;
        }

        request.setCharacterEncoding("UTF-8");

        try {
            int auctionId = Integer.parseInt(
                    request.getParameter("auctionId"));

            BigDecimal startingPrice = new BigDecimal(
                    request.getParameter("startingPrice"));

            BigDecimal minIncrement = new BigDecimal(
                    request.getParameter("minIncrement"));

            LocalDateTime startTime = LocalDateTime.parse(
                    request.getParameter("startTime"));

            LocalDateTime endTime = LocalDateTime.parse(
                    request.getParameter("endTime"));

            boolean updated = editService.updateAuction(
                    auctionId,
                    sellerId,
                    startingPrice,
                    minIncrement,
                    startTime,
                    endTime
            );

            if (updated) {
                response.sendRedirect(
                        request.getContextPath()
                        + "/my-auctions?updated=1");
            } else {
                response.sendError(
                        HttpServletResponse.SC_FORBIDDEN,
                        "Auction cannot be updated");
            }

        } catch (DateTimeParseException |
                 IllegalArgumentException e) {

            request.setAttribute(
                    "error", e.getMessage());

            request.getRequestDispatcher("/edit-auction.jsp")
                   .forward(request, response);

        } catch (SQLException e) {
            throw new ServletException(
                    "Unable to update auction", e);
        }
    }

    private Integer getLoggedInUserId(
            HttpServletRequest request) {

        HttpSession session = request.getSession(false);

        if (session == null) {
            return null;
        }

        Object userId = session.getAttribute("userId");

        return userId instanceof Integer
                ? (Integer) userId
                : null;
    }
}
