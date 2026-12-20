
<%@ page language="java"
    contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" %>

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

                <button class="btn btn-success" disabled>
                    Place Bid (Coming Soon)
                </button>

            <% } else if ("PENDING".equals(status)) { %>

                <div class="alert alert-warning">
                    This auction has not started yet.
                </div>

            <% } else { %>

                <div class="alert alert-secondary">
                    This auction has ended.
                </div>

            <% } %>

        </div>

    </div>

</div>

</body>
</html>
