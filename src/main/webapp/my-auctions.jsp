<%@ page language="java"
    contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" %>

<%@ page import="java.util.List" %>
<%@ page import="java.time.LocalDateTime" %>
<%@ page import="com.bidsphere.model.Auction" %>

<%
    // Check login session
    if (session.getAttribute("userId") == null) {
        response.sendRedirect(
            request.getContextPath() + "/login.jsp");
        return;
    }

    // Get auctions sent by Servlet
    List<Auction> auctions =
        (List<Auction>) request.getAttribute("auctions");
%>

<!DOCTYPE html>
<html lang="en">

<head>
    <meta charset="UTF-8">

    <meta name="viewport"
          content="width=device-width, initial-scale=1.0">

    <title>My Auctions | BidSphere</title>

    <link rel="stylesheet"
          href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css">
</head>

<body class="bg-light">

<div class="container py-5">

    <div class="d-flex justify-content-between
                align-items-center mb-4">

        <h2>My Auctions</h2>

        <a href="<%= request.getContextPath() %>/create-auction"
           class="btn btn-primary">
            + Create Auction
        </a>

    </div>

    <% if ("1".equals(request.getParameter("updated"))) { %>
        <div class="alert alert-success">
            Auction updated successfully!
        </div>
    <% } %>
    
    <% if ("1".equals(request.getParameter("cancelled"))) { %>
    <div class="alert alert-success">
        Auction cancelled successfully!
    </div>
<% } %>

    <div class="card shadow-sm">

        <div class="card-body">

            <div class="table-responsive">

                <table class="table table-bordered table-hover align-middle">

                    <thead class="table-dark">

                        <tr>
                            <th>Auction ID</th>
                            <th>Product Name</th>
                            <th>Starting Price</th>
                            <th>Current Price</th>
                            <th>Minimum Increment</th>
                            <th>Start Time</th>
                            <th>End Time</th>
                            <th>Status</th>
                            <th>Actions</th>
                        </tr>

                    </thead>

                    <tbody>

                    <% if (auctions != null && !auctions.isEmpty()) { %>

                        <% for (Auction auction : auctions) { %>

                        <tr>

                            <td><%= auction.getId() %></td>

                            <td><%= auction.getProductName() %></td>

                            <td>₹<%= auction.getStartingPrice() %></td>

                            <td>₹<%= auction.getCurrentPrice() %></td>

                            <td>₹<%= auction.getMinIncrement() %></td>

                            <td><%= auction.getStartTime() %></td>

                            <td><%= auction.getEndTime() %></td>

                            <td>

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

                            </td>

                            <td>

                                <a href="<%= request.getContextPath() %>/auction-details?id=<%= auction.getId() %>"
                                   class="btn btn-sm btn-info mb-1">
                                    View
                                </a>

                                <%
                                    boolean canEdit =
                                        "PENDING".equalsIgnoreCase(
                                            auction.getStatus())
                                        && auction.getStartTime() != null
                                        && auction.getStartTime().isAfter(
                                            LocalDateTime.now());
                                %>

                              
<% if (canEdit) { %>

    <!-- Edit Auction Button -->
    <a href="<%= request.getContextPath() %>/edit-auction?id=<%= auction.getId() %>"
       class="btn btn-sm btn-warning mb-1">
        Edit
    </a>

    <!-- Cancel Auction Form -->
    <form action="<%= request.getContextPath() %>/cancel-auction"
          method="post"
          class="d-inline"
          onsubmit="return confirm('Are you sure you want to cancel this auction?');">

        <input type="hidden"
               name="auctionId"
               value="<%= auction.getId() %>">

        <button type="submit"
                class="btn btn-sm btn-danger mb-1">
            Cancel
        </button>

    </form>

<% } %>


                            </td>

                        </tr>

                        <% } %>

                    <% } else { %>

                        <tr>

                            <td colspan="9"
                                class="text-center py-4">

                                You haven't created any auctions yet.

                            </td>

                        </tr>

                    <% } %>

                    </tbody>

                </table>

            </div>

        </div>

    </div>

    <div class="mt-4">

        <a href="<%= request.getContextPath() %>/dashboard.jsp"
           class="btn btn-secondary">
            Back to Dashboard
        </a>

    </div>

</div>

</body>
</html>
