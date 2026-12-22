<%@ page language="java"
    contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" %>

<%@ page import="jakarta.servlet.http.HttpSession" %>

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
    HttpSession userSession = request.getSession(false);

    if (userSession == null ||
        userSession.getAttribute("userId") == null) {

        response.sendRedirect(
            request.getContextPath() + "/login.jsp"
        );

        return;
    }

    String userName =
        (String) userSession.getAttribute("userName");

    String userRole =
        (String) userSession.getAttribute("userRole");
%>

<!DOCTYPE html>
<html lang="en">

<head>

    <meta charset="UTF-8">

    <meta name="viewport"
          content="width=device-width, initial-scale=1.0">

    <title>Dashboard | BidSphere</title>

    <link rel="stylesheet"
          href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css">

    <link rel="stylesheet"
          href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css">

    <style>

        body {
            background-color: #f4f6f9;
        }

        .dashboard-header {
            background-color: #163b70;
            color: white;
            padding: 20px;
        }

        .dashboard-card {
            border: none;
            border-radius: 12px;
            box-shadow: 0 3px 12px rgba(0, 0, 0, 0.08);
        }

        .card-icon {
            font-size: 35px;
            color: #163b70;
            margin-bottom: 15px;
        }

    </style>

</head>

<body>

    <!-- Dashboard Header -->

    <header class="dashboard-header">

        <div class="container d-flex flex-wrap gap-3
                    justify-content-between align-items-center">

            <h3 class="mb-0">BidSphere Dashboard</h3>

            <div class="d-flex gap-2">

                <a href="<%= request.getContextPath() %>/index.jsp"
                   class="btn btn-light">

                    Home

                </a>

                <form action="<%= request.getContextPath() %>/logout"
                      method="post"
                      class="m-0">

                    <button type="submit"
                            class="btn btn-danger">

                        Logout

                    </button>

                </form>

            </div>

        </div>

    </header>

    <!-- Dashboard Content -->

    <main class="container py-5">

        <h2>Welcome, <%= escapeHtml(userName) %>!</h2>

        <p class="text-muted mb-4">

            Manage your auctions and bidding activities.

        </p>

        <div class="row g-4">

            <!-- My Profile -->

            <div class="col-12 col-md-6 col-lg-4">

                <div class="card dashboard-card h-100 p-4">

                    <i class="bi bi-person-circle card-icon"></i>

                    <h5>My Profile</h5>

                    <p>
                        Name: <%= escapeHtml(userName) %>
                    </p>

                    <p>
                        Role: <%= escapeHtml(userRole) %>
                    </p>

                    <a href="<%= request.getContextPath() %>/profile"
                       class="btn btn-primary mt-auto">

                        View Profile

                    </a>

                </div>

            </div>

            <!-- My Bids -->

            <div class="col-12 col-md-6 col-lg-4">

                <div class="card dashboard-card h-100 p-4">

                    <i class="bi bi-hammer card-icon"></i>

                    <h5>My Bids</h5>

                    <p>View your bidding history.</p>

                    <a href="<%= request.getContextPath() %>/my-bids"
                       class="btn btn-primary mt-auto">

                        My Bids

                    </a>

                </div>

            </div>

            <!-- My Auctions -->

            <div class="col-12 col-md-6 col-lg-4">

                <div class="card dashboard-card h-100 p-4">

                    <i class="bi bi-box-seam card-icon"></i>

                    <h5>My Auctions</h5>

                    <p>Manage your listed auctions.</p>

                    <div class="d-grid gap-2 mt-auto">

                        <a href="<%= request.getContextPath() %>/create-auction"
                           class="btn btn-primary">

                            Create Auction

                        </a>

                        <a href="<%= request.getContextPath() %>/my-auctions"
                           class="btn btn-outline-primary">

                            View My Auctions

                        </a>

                    </div>

                </div>

            </div>

            <!-- My Won Auctions -->

            <div class="col-12 col-md-6 col-lg-4">

                <div class="card dashboard-card h-100 p-4">

                    <i class="bi bi-trophy card-icon"></i>

                    <h5>My Won Auctions</h5>

                    <p>View the auctions you have won.</p>

                    <a href="<%= request.getContextPath() %>/my-won-auctions"
                       class="btn btn-success mt-auto">

                        My Won Auctions

                    </a>

                </div>

            </div>

        </div>

    </main>

</body>

</html>
