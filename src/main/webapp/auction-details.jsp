
<%@ page language="java"
    contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="com.bidsphere.model.Bid" %>
<%@ page import="java.time.format.DateTimeFormatter" %>
<%@ page import="com.bidsphere.model.Auction" %>
<%@ page import="java.time.LocalDateTime" %>
<%@ page import="java.time.format.DateTimeFormatter" %>

<%!
    private String escapeHtml(String value) {
        if (value == null) {
            return "";
        }

        return value.replace("&", "&amp;")
                    .replace("<", "&lt;")
                    .replace(">", "&gt;")
                    .replace("\"", "&quot;")
                    .replace("'", "&#39;");
    }
%>

<%
    Auction auction =
        (Auction) request.getAttribute("auction");

    if (auction == null) {
        response.sendError(404, "Auction not found");
        return;
    }

    LocalDateTime now = LocalDateTime.now();

    String status;

    if (now.isBefore(auction.getStartTime())) {
        status = "PENDING";
    } else if (!now.isBefore(auction.getEndTime())) {
        status = "ENDED";
    } else {
        status = "ACTIVE";
    }

    DateTimeFormatter formatter =
        DateTimeFormatter.ofPattern("dd MMM yyyy, hh:mm a");
%>

<!DOCTYPE html>
<html lang="en">

<head>
    <meta charset="UTF-8">

    <meta name="viewport"
          content="width=device-width, initial-scale=1.0">

    <title>Auction Details | BidSphere</title>

    <link rel="stylesheet"
          href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css">
</head>

<body class="bg-light">

<div class="container py-5">

    <div class="mb-4">
        <a href="<%= request.getContextPath() %>/browse-auctions"
           class="btn btn-outline-secondary">
            Back to Auctions
        </a>
    </div>

    <div class="card shadow-sm">

        <div class="card-header bg-primary text-white">
            <h3 class="mb-0">Auction Details</h3>
        </div>

        <div class="card-body p-4">

           
<h4 class="mb-2">
  <%= escapeHtml(auction.getProductName()) %>
</h4>

<p class="text-muted">
    Auction #<%= auction.getId() %>
</p>

<div class="mt-4">

    <h5>Product Description</h5>

    <%= escapeHtml(
        auction.getProductDescription() != null
        ? auction.getProductDescription()
        : "No description available"
    ) %>

    <h5>Seller Information</h5>

    <%= escapeHtml(auction.getSellerName()) %>

</div>
           

            <hr>

            <div class="row">

                <div class="col-md-6">

                    <p>
                        <strong>Starting Price:</strong>
                        ₹<%= auction.getStartingPrice() %>
                    </p>

                    <p>
                        <strong>Current Price:</strong>
                        ₹<%= auction.getCurrentPrice() %>
                    </p>

                    <p>
                        <strong>Minimum Increment:</strong>
                        ₹<%= auction.getMinIncrement() %>
                    </p>

                </div>

                <div class="col-md-6">

                    <p>
                        <strong>Start Time:</strong>
                        <%= auction.getStartTime().format(formatter) %>
                    </p>

                    <p>
                        <strong>End Time:</strong>
                        <%= auction.getEndTime().format(formatter) %>
                    </p>

                    <p>
                        <strong>Status:</strong>

                        <% if ("ACTIVE".equals(status)) { %>

                            <span class="badge bg-success">
                                ACTIVE
                            </span>

                        <% } else if ("PENDING".equals(status)) { %>

                            <span class="badge bg-warning text-dark">
                                PENDING
                            </span>

                        <% } else { %>

                            <span class="badge bg-secondary">
                                ENDED
                            </span>

                        <% } %>

                    </p>

                </div>

            </div>

            <hr>

           <% if ("ACTIVE".equals(status)) { %>
           
           
           
<%
    String bidError =
        (String) session.getAttribute("bidError");

    if (bidError != null) {
        session.removeAttribute("bidError");
    }

    boolean bidSuccess =
        "1".equals(request.getParameter("bidSuccess"));
%>

<% if (bidSuccess) { %>

    <div class="alert alert-success">
        Your bid was placed successfully!
    </div>

<% } %>

<% if (bidError != null) { %>

    <div class="alert alert-danger">
        <%= escapeHtml(bidError) %>
    </div>

<% } %>

<% if ("ACTIVE".equals(status)) { %>

    <h5 class="mb-3">Place Your Bid</h5>

    <form action="<%= request.getContextPath() %>/place-bid"
          method="post">

        <input type="hidden"
               name="auctionId"
               value="<%= auction.getId() %>">

        <div class="mb-3">

            <label for="bidAmount" class="form-label">
                Bid Amount (₹)
            </label>

            <input type="number"
                   class="form-control"
                   id="bidAmount"
                   name="bidAmount"
                   step="0.01"
                   min="<%= auction.getCurrentPrice()
                                  .add(auction.getMinIncrement()) %>"
                   required>

            <div class="form-text">
                Minimum bid:
                ₹<%= auction.getCurrentPrice()
                             .add(auction.getMinIncrement()) %>
            </div>

        </div>

        <button type="submit" class="btn btn-success">
            Place Bid
        </button>

    </form>

<% } else if ("PENDING".equals(status)) { %>

    <div class="alert alert-warning">
        This auction has not started yet.
    </div>

<% } else { %>

    <div class="alert alert-secondary">
        This auction has ended.
    </div>

<% } %>
           
        <% } %>   
           
         

        </div>

    </div>
    
    
<hr class="my-4">

<h4 class="mb-3">Bid History</h4>

<%
    List<Bid> bidHistory =
        (List<Bid>) request.getAttribute("bidHistory");

    DateTimeFormatter bidFormatter =
        DateTimeFormatter.ofPattern("dd MMM yyyy, hh:mm a");
%>

<% if (bidHistory == null || bidHistory.isEmpty()) { %>

    <div class="alert alert-info">
        No bids have been placed for this auction yet.
    </div>

<% } else { %>

    <div class="table-responsive">
        <table class="table table-bordered table-striped">

            <thead class="table-dark">
                <tr>
                    <th>Bid ID</th>
                    <th>Bidder ID</th>
                    <th>Bid Amount</th>
                    <th>Bid Time</th>
                </tr>
            </thead>

            <tbody>

                <% for (Bid bid : bidHistory) { %>

                    <tr>
                        <td><%= bid.getId() %></td>

                        <td><%= bid.getBidderId() %></td>

                        <td>
                            ₹<%= bid.getBidAmount() %>
                        </td>

                        <td>
                            <%= bid.getBidTime() == null
                                ? "N/A"
                                : bid.getBidTime().format(bidFormatter) %>
                        </td>
                    </tr>

                <% } %>

            </tbody>

        </table>
    </div>

<% } %>
    

</div>

</body>
</html>
