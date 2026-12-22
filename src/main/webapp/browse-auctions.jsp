<%@ page language="java"
    contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" %>

<%@ page import="java.util.List" %>
<%@ page import="com.bidsphere.model.Auction" %>
<%@ page import="com.bidsphere.model.Category" %>

<%!
    // Escape HTML to prevent XSS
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
    List<Auction> auctions =
        (List<Auction>) request.getAttribute("auctions");

    List<Category> categories =
        (List<Category>) request.getAttribute("categories");

    String keyword = (String) request.getAttribute("keyword");

    String status = (String) request.getAttribute("status");

    Integer categoryId =
        (Integer) request.getAttribute("categoryId");

    String sortBy = (String) request.getAttribute("sortBy");

    if (keyword == null) {
        keyword = "";
    }

    if (status == null) {
        status = "ALL";
    }

    if (categoryId == null) {
        categoryId = 0;
    }

    if (sortBy == null) {
        sortBy = "NEWEST";
    }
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

    <!-- Page Heading -->

    <div class="d-flex justify-content-between
                align-items-center mb-4">

        <h2>Browse Auctions</h2>

        <a href="<%= request.getContextPath() %>/"
           class="btn btn-outline-secondary">
            Home
        </a>

    </div>

    <!-- Search and Filter Section -->

    <div class="card shadow-sm mb-4">

        <div class="card-body">

            <form action="<%= request.getContextPath() %>/browse-auctions"
                  method="get">

                <div class="row g-3 align-items-end">

                    <!-- Search Product -->

                    <div class="col-12 col-lg-3">

                        <label class="form-label" for="keyword">
                            Search Product
                        </label>

                        <input type="text"
                               id="keyword"
                               name="keyword"
                               class="form-control"
                               placeholder="Search product..."
                               value="<%= escapeHtml(keyword) %>">

                    </div>

                    <!-- Auction Status -->

                    <div class="col-6 col-lg-2">

                        <label class="form-label" for="status">
                            Status
                        </label>

                        <select id="status"
                                name="status"
                                class="form-select">

                            <option value="ALL"
                                <%= "ALL".equals(status)
                                    ? "selected" : "" %>>
                                All Statuses
                            </option>

                            <option value="ACTIVE"
                                <%= "ACTIVE".equals(status)
                                    ? "selected" : "" %>>
                                Active
                            </option>

                            <option value="PENDING"
                                <%= "PENDING".equals(status)
                                    ? "selected" : "" %>>
                                Pending
                            </option>

                            <option value="ENDED"
                                <%= "ENDED".equals(status)
                                    ? "selected" : "" %>>
                                Ended
                            </option>

                        </select>

                    </div>

                    <!-- Dynamic Category Dropdown -->

                    <div class="col-6 col-lg-2">

                        <label class="form-label" for="categoryId">
                            Category
                        </label>

                        <select id="categoryId"
                                name="categoryId"
                                class="form-select">

                            <option value="0"
                                <%= categoryId == 0
                                    ? "selected" : "" %>>
                                All Categories
                            </option>

                            <% if (categories != null) { %>

                                <% for (Category category : categories) { %>

                                    <option value="<%= category.getId() %>"
                                        <%= category.getId() == categoryId
                                            ? "selected" : "" %>>

                                        <%= escapeHtml(category.getCategoryName()) %>

                                    </option>

                                <% } %>

                            <% } %>

                        </select>

                    </div>

                    <!-- Sort By Dropdown -->

                    <div class="col-12 col-lg-3">

                        <label class="form-label" for="sortBy">
                            Sort By
                        </label>

                        <select id="sortBy"
                                name="sortBy"
                                class="form-select">

                            <option value="NEWEST"
                                <%= "NEWEST".equals(sortBy)
                                    ? "selected" : "" %>>
                                Newest First
                            </option>

                            <option value="OLDEST"
                                <%= "OLDEST".equals(sortBy)
                                    ? "selected" : "" %>>
                                Oldest First
                            </option>

                            <option value="PRICE_ASC"
                                <%= "PRICE_ASC".equals(sortBy)
                                    ? "selected" : "" %>>
                                Price: Low to High
                            </option>

                            <option value="PRICE_DESC"
                                <%= "PRICE_DESC".equals(sortBy)
                                    ? "selected" : "" %>>
                                Price: High to Low
                            </option>

                        </select>

                    </div>

                    <!-- Search Button -->

                    <div class="col-6 col-lg-1">

                        <button type="submit"
                                class="btn btn-primary w-100 px-1">
                            Search
                        </button>

                    </div>

                    <!-- Reset Button -->

                    <div class="col-6 col-lg-1">

                        <a href="<%= request.getContextPath() %>/browse-auctions"
                           class="btn btn-outline-secondary w-100 px-1">
                            Reset
                        </a>

                    </div>

                </div>

            </form>

        </div>

    </div>

    <!-- Result Count -->

    <div class="mb-3 text-muted">

        <strong>
            <%= auctions != null ? auctions.size() : 0 %>
        </strong>

        auctions found

    </div>

    <!-- Auction Cards -->

    <div class="row g-4">

        <% if (auctions != null && !auctions.isEmpty()) { %>

            <% for (Auction auction : auctions) { %>

                <div class="col-12 col-md-6 col-lg-4">

                    <div class="card h-100 shadow-sm">

                        <div class="card-body">

                            <h5 class="card-title">
                                <%= escapeHtml(auction.getProductName()) %>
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
                                        <%= escapeHtml(auction.getStatus()) %>
                                    </span>

                                <% } %>

                            </p>

                        </div>

                        <!-- View Details Button -->

                        <div class="card-footer bg-white">

                            <a href="<%= request.getContextPath() %>/auction-details?id=<%= auction.getId() %>"
                               class="btn btn-primary w-100">
                                View Details
                            </a>

                        </div>

                    </div>

                </div>

            <% } %>

        <% } else { %>

            <!-- No Results Message -->

            <div class="col-12">

                <div class="alert alert-info text-center py-4">

                    <h5>No Auctions Found</h5>

                    <p>
                        Try a different product name,
                        status or category.
                    </p>

                    <a href="<%= request.getContextPath() %>/browse-auctions"
                       class="btn btn-primary">
                        View All Auctions
                    </a>

                </div>

            </div>

        <% } %>

    </div>

</div>

</body>

</html>
