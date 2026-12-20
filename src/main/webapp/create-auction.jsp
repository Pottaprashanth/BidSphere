<%@ page language="java"
    contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="com.bidsphere.model.Category" %>
<%@ page import="jakarta.servlet.http.HttpSession" %>

<%
    HttpSession userSession = request.getSession(false);

    if (userSession == null ||
        userSession.getAttribute("userId") == null) {

        response.sendRedirect(
            request.getContextPath() + "/login.jsp");
        return;
    }
%>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport"
          content="width=device-width, initial-scale=1.0">

    <title>Create Auction | BidSphere</title>

    <link rel="stylesheet"
          href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css">
</head>

<body class="bg-light">

<div class="container py-5">

    <div class="row justify-content-center">
        <div class="col-md-8">

            <div class="card shadow-sm">

                <div class="card-header bg-dark text-white">
                    <h3 class="mb-0">Create New Auction</h3>
                </div>

                <div class="card-body p-4">

                    <% if (request.getAttribute("success") != null) { %>
                        <div class="alert alert-success">
                            <%= request.getAttribute("success") %>
                        </div>
                    <% } %>

                    <% if (request.getAttribute("error") != null) { %>
                        <div class="alert alert-danger">
                            <%= request.getAttribute("error") %>
                        </div>
                    <% } %>

                    <form action="<%= request.getContextPath() %>/create-auction"
                          method="post">

                        <h5>Product Details</h5>
                        <hr>

                        <div class="mb-3">
                            <label class="form-label">Product Name</label>
                            <input type="text"
                                   name="name"
                                   class="form-control"
                                   maxlength="100"
                                   required>
                        </div>

                        <div class="mb-3">
                            <label class="form-label">Description</label>
                            <textarea name="description"
                                      class="form-control"
                                      rows="3"></textarea>
                        </div>

                        <div class="mb-3">
                            <label class="form-label">Image URL</label>
                            <input type="url"
                                   name="image"
                                   class="form-control"
                                   maxlength="255"
                                   placeholder="https://example.com/product.jpg">
                        </div>

                
<div class="mb-3">

    <label class="form-label">Select Category</label>

    <select name="categoryId"
            class="form-select"
            required>

        <option value="">-- Select Category --</option>

        <%
            List<Category> categories =
                (List<Category>) request.getAttribute("categories");

            if (categories != null) {
                for (Category category : categories) {
        %>

        <option value="<%= category.getId() %>">
            <%= category.getCategoryName() %>
        </option>

        <%
                }
            }
        %>

    </select>

</div>


                        <h5 class="mt-4">Auction Details</h5>
                        <hr>

                        <div class="mb-3">
                            <label class="form-label">Starting Price (₹)</label>
                            <input type="number"
                                   name="startingPrice"
                                   class="form-control"
                                   min="0.01"
                                   step="0.01"
                                   required>
                        </div>

                        <div class="mb-3">
                            <label class="form-label">Minimum Bid Increment (₹)</label>
                            <input type="number"
                                   name="minIncrement"
                                   class="form-control"
                                   min="0.01"
                                   step="0.01"
                                   required>
                        </div>

                        <div class="mb-3">
                            <label class="form-label">Start Date & Time</label>
                            <input type="datetime-local"
                                   name="startTime"
                                   class="form-control"
                                   required>
                        </div>

                        <div class="mb-3">
                            <label class="form-label">End Date & Time</label>
                            <input type="datetime-local"
                                   name="endTime"
                                   class="form-control"
                                   required>
                        </div>

                        <div class="d-flex justify-content-between mt-4">

                            <a href="<%= request.getContextPath() %>/dashboard.jsp"
                               class="btn btn-secondary">
                                Back to Dashboard
                            </a>

                            <button type="submit"
                                    class="btn btn-primary">
                                Create Auction
                            </button>

                        </div>

                    </form>

                </div>
            </div>

        </div>
    </div>

</div>

</body>
</html>
