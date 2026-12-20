
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" %>

<%@ page import="java.util.List" %>
<%@ page import="java.time.format.DateTimeFormatter" %>
<%@ page import="com.bidsphere.model.Bid" %>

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
    // Check login session
    if (session.getAttribute("userId") == null) {
        response.sendRedirect(
            request.getContextPath() + "/login.jsp");
        return;
    }

    List<Bid> myBids =
        (List<Bid>) request.getAttribute("myBids");

    DateTimeFormatter formatter =
        DateTimeFormatter.ofPattern("dd MMM yyyy, hh:mm a");
%>

<!DOCTYPE html>
<html lang="en">

<head>
    <meta charset="UTF-8">
    <meta name="viewport"
          content="width=device-width, initial-scale=1.0">

    <title>My Bids | BidSphere</title>

    <link rel="stylesheet"
          href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css">
</head>

<body class="bg-light">

<div class="container mt-5">

    <h2 class="mb-4">My Bids</h2>

    <% if (myBids == null || myBids.isEmpty()) { %>

        <div class="alert alert-info">
            You haven't placed any bids yet.
        </div>

    <% } else { %>

        <div class="table-responsive">

            <table class="table table-bordered table-striped">

                <thead class="table-dark">

                    <tr>
                        <th>Bid ID</th>
                        <th>Product Name</th>
                        <th>Bid Amount</th>
                        <th>Bid Time</th>
                        <th>Action</th>
                    </tr>

                </thead>

                <tbody>

                    <% for (Bid bid : myBids) { %>

                        <tr>

                            <td><%= bid.getId() %></td>

                            <td>
                                <%= escapeHtml(bid.getProductName()) %>
                            </td>

                            <td>
                                ₹<%= bid.getBidAmount() %>
                            </td>

                            <td>
                                <%= bid.getBidTime() == null
                                    ? "N/A"
                                    : bid.getBidTime().format(formatter) %>
                            </td>

                            <td>
                                <a href="<%= request.getContextPath() %>/auction-details?id=<%= bid.getAuctionId() %>"
                                   class="btn btn-primary btn-sm">
                                    View Auction
                                </a>
                            </td>

                        </tr>

                    <% } %>

                </tbody>

            </table>

        </div>

    <% } %>

    <a href="<%= request.getContextPath() %>/dashboard.jsp"
       class="btn btn-secondary mt-3">
        Back to Dashboard
    </a>

</div>

</body>
</html>
