
<%@ page language="java"
    contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" %>

<%@ page import="java.util.List" %>
<%@ page import="com.bidsphere.model.Auction" %>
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
    if (session.getAttribute("userId") == null) {
        response.sendRedirect(
                request.getContextPath() + "/login.jsp");
        return;
    }

    List<Auction> wonAuctions =
            (List<Auction>) request.getAttribute("wonAuctions");

    DateTimeFormatter formatter =
            DateTimeFormatter.ofPattern("dd MMM yyyy, hh:mm a");
%>

<!DOCTYPE html>
<html lang="en">

<head>
    <meta charset="UTF-8">

    <meta name="viewport"
          content="width=device-width, initial-scale=1.0">

    <title>My Won Auctions | BidSphere</title>

    <link rel="stylesheet"
          href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css">

</head>

<body class="bg-light">

<div class="container py-5">

    <div class="d-flex justify-content-between align-items-center mb-4">

        <h2>My Won Auctions</h2>

        <a href="<%= request.getContextPath() %>/dashboard.jsp"
           class="btn btn-outline-primary">
            Back to Dashboard
        </a>

    </div>

    <% if (wonAuctions == null || wonAuctions.isEmpty()) { %>

        <div class="alert alert-info">
            You haven't won any auctions yet.
        </div>

        <a href="<%= request.getContextPath() %>/browse-auctions"
           class="btn btn-primary">
            Browse Auctions
        </a>

    <% } else { %>

        <div class="row g-4">

            <% for (Auction auction : wonAuctions) { %>

                <div class="col-md-6 col-lg-4">

                    <div class="card h-100 shadow-sm">

                        <div class="card-header bg-success text-white">
                            <h5 class="mb-0">
                                Auction Won
                            </h5>
                        </div>

                        <div class="card-body">

                            <h5 class="card-title">
                                <%= escapeHtml(auction.getProductName()) %>
                            </h5>

                            <p class="text-muted">
                                Auction #<%= auction.getId() %>
                            </p>

                            <p>
                                <strong>Seller:</strong>
                                <%= escapeHtml(auction.getSellerName()) %>
                            </p>

                            <p>
                                <strong>Winning Amount:</strong>
                                <span class="text-success fw-bold">
                                    ₹<%= auction.getWinningAmount() %>
                                </span>
                            </p>

                            <p>
                                <strong>Ended On:</strong>
                                <%= auction.getEndTime().format(formatter) %>
                            </p>

                            <a href="<%= request.getContextPath() %>/auction-details?id=<%= auction.getId() %>"
                               class="btn btn-primary">
                                View Auction
                            </a>

                        </div>

                    </div>

                </div>

            <% } %>

        </div>

    <% } %>

</div>

</body>
</html>
