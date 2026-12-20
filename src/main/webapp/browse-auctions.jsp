
<%@ page language="java"
    contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" %>

<%@ page import="java.util.List" %>
<%@ page import="com.bidsphere.model.Auction" %>

<%
    List<Auction> auctions =
        (List<Auction>) request.getAttribute("auctions");
%>

<!DOCTYPE html>
<html lang="en">

<head>
    <meta charset="UTF-8">

    <meta name="viewport"
          content="width=device-width, initial-scale=1.0">

    <title>Browse Auctions | BidSphere</title>

    <link rel="stylesheet"
          href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css">
</head>

<body class="bg-light">

<div class="container py-5">

    <div class="d-flex justify-content-between align-items-center mb-4">
        <h2>Browse Auctions</h2>

        <a href="<%= request.getContextPath() %>/"
           class="btn btn-outline-secondary">
            Home
        </a>
    </div>

    <div class="row g-4">

        <% if (auctions != null && !auctions.isEmpty()) { %>

            <% for (Auction auction : auctions) { %>

                <div class="col-12 col-md-6 col-lg-4">

                    <div class="card h-100 shadow-sm">

                        <div class="card-body">

                            <h5 class="card-title">
                                <%= auction.getProductName() %>
                            </h5>

                            <p class="text-muted">
                                Auction #<%= auction.getId() %>
                            </p>

                            <hr>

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

                            <p>
                                <strong>Start:</strong>
                                <%= auction.getStartTime() %>
                            </p>

                            <p>
                                <strong>End:</strong>
                                <%= auction.getEndTime() %>
                            </p>

                            <p>
                                <strong>Status:</strong>

                                <% if ("ACTIVE".equalsIgnoreCase(
                                        auction.getStatus())) { %>

                                    <span class="badge bg-success">
                                        ACTIVE
                                    </span>

                                <% } else if ("PENDING".equalsIgnoreCase(
                                        auction.getStatus())) { %>

                                    <span class="badge bg-warning text-dark">
                                        PENDING
                                    </span>

                                <% } else { %>

                                    <span class="badge bg-secondary">
                                        <%= auction.getStatus() %>
                                    </span>

                                <% } %>

                            </p>

                        </div>

                        <div class="card-footer bg-white">

                            <button class="btn btn-primary w-100"
                                    disabled>
                                View Details (Coming Soon)
                            </button>

                        </div>

                    </div>

                </div>

            <% } %>

        <% } else { %>

            <div class="col-12">
                <div class="alert alert-info text-center">
                    No auctions available at the moment.
                </div>
            </div>

        <% } %>

    </div>

</div>

</body>
</html>
