<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" %>
<%@ page import="com.bidsphere.model.Auction" %>
<%@ page import="java.time.format.DateTimeFormatter" %>

<%
    Auction auction = (Auction) request.getAttribute("auction");

    if (auction == null) {
        response.sendRedirect(request.getContextPath() + "/my-auctions");
        return;
    }

    DateTimeFormatter formatter =
            DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm");

    String error = (String) request.getAttribute("error");
%>

<!DOCTYPE html>
<html lang="en">

<head>
    <meta charset="UTF-8">
    <meta name="viewport"
          content="width=device-width, initial-scale=1.0">

    <title>Edit Auction | BidSphere</title>

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
          rel="stylesheet">

    <link rel="stylesheet"
          href="<%= request.getContextPath() %>/CSS/style.css">
</head>

<body>

    <jsp:include page="/includes/header.jsp" />

    <section class="container py-5">

        <div class="row justify-content-center">

            <div class="col-12 col-md-8 col-lg-7">

                <div class="card shadow-sm">

                    <div class="card-body p-4">

                        <h2 class="mb-3">Edit Auction</h2>

                        <p class="text-muted">
                            Update your auction before bidding starts.
                        </p>

                        <% if (error != null) { %>
                            <div class="alert alert-danger">
                                <%= error %>
                            </div>
                        <% } %>

                        <form action="<%= request.getContextPath() %>/edit-auction"
                              method="post">

                            <input type="hidden"
                                   name="auctionId"
                                   value="<%= auction.getId() %>">

                            <div class="mb-3">

                                <label class="form-label">
                                    Product Name
                                </label>

                                <input type="text"
                                       class="form-control"
                                       value="<%= auction.getProductName() %>"
                                       disabled>

                            </div>

                            <div class="mb-3">

                                <label for="startingPrice"
                                       class="form-label">
                                    Starting Price (₹)
                                </label>

                                <input type="number"
                                       class="form-control"
                                       id="startingPrice"
                                       name="startingPrice"
                                       min="0.01"
                                       step="0.01"
                                       value="<%= auction.getStartingPrice() %>"
                                       required>

                            </div>

                            <div class="mb-3">

                                <label for="minIncrement"
                                       class="form-label">
                                    Minimum Bid Increment (₹)
                                </label>

                                <input type="number"
                                       class="form-control"
                                       id="minIncrement"
                                       name="minIncrement"
                                       min="0.01"
                                       step="0.01"
                                       value="<%= auction.getMinIncrement() %>"
                                       required>

                            </div>

                            <div class="mb-3">

                                <label for="startTime"
                                       class="form-label">
                                    Start Date and Time
                                </label>

                                <input type="datetime-local"
                                       class="form-control"
                                       id="startTime"
                                       name="startTime"
                                       value="<%= auction.getStartTime().format(formatter) %>"
                                       required>

                            </div>

                            <div class="mb-4">

                                <label for="endTime"
                                       class="form-label">
                                    End Date and Time
                                </label>

                                <input type="datetime-local"
                                       class="form-control"
                                       id="endTime"
                                       name="endTime"
                                       value="<%= auction.getEndTime().format(formatter) %>"
                                       required>

                            </div>

                            <div class="d-flex gap-2">

                                <button type="submit"
                                        class="btn btn-primary">
                                    Save Changes
                                </button>

                                <a href="<%= request.getContextPath() %>/my-auctions"
                                   class="btn btn-secondary">
                                    Cancel
                                </a>

                            </div>

                        </form>

                    </div>

                </div>

            </div>

        </div>

    </section>

    <jsp:include page="/includes/footer.jsp" />

</body>
</html>
