<%@ page language="java"
    contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="com.bidsphere.model.AdminDashboard" %>

<%
    AdminDashboard dashboard =
        (AdminDashboard) request.getAttribute("dashboard");

    if (dashboard == null) {

        response.sendRedirect(
            request.getContextPath() + "/admin-dashboard");

        return;
    }

    int total = dashboard.getTotalAuctions();

    double activePercentage = total == 0 ? 0 :
        dashboard.getActiveAuctions() * 100.0 / total;

    double pendingPercentage = total == 0 ? 0 :
        dashboard.getPendingAuctions() * 100.0 / total;

    double endedPercentage = total == 0 ? 0 :
        dashboard.getEndedAuctions() * 100.0 / total;

    double cancelledPercentage = total == 0 ? 0 :
        dashboard.getCancelledAuctions() * 100.0 / total;
%>

<!DOCTYPE html>
<html lang="en">

<head>

    <meta charset="UTF-8">

    <meta name="viewport"
          content="width=device-width, initial-scale=1.0">

    <title>Admin Dashboard | BidSphere</title>

    <link rel="stylesheet"
          href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css">

    <link rel="stylesheet"
          href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css">

    <style>

        body {
            background-color: #F1F5F9;
            font-family: Arial, sans-serif;
        }

        .admin-header {
            background-color: #0F172A;
            color: white;
        }

        .brand {
            color: #F97316;
            font-size: 26px;
            font-weight: bold;
        }

        .sidebar {
            background-color: #1E293B;
            min-height: calc(100vh - 76px);
        }

        .sidebar a,
        .sidebar .disabled-link {
            display: block;
            color: #CBD5E1;
            text-decoration: none;
            padding: 14px;
            margin-bottom: 8px;
            border-radius: 8px;
        }

        .sidebar a:hover,
        .sidebar a.active {
            background-color: #334155;
            color: #F97316;
        }

        .sidebar .disabled-link {
            opacity: 0.6;
        }

        .stat-card {
            background-color: white;
            border-radius: 12px;
            padding: 22px;
            height: 100%;
            box-shadow: 0 3px 10px rgba(0,0,0,0.06);
            transition: transform 0.2s;
        }

        .stat-card:hover {
            transform: translateY(-4px);
        }

        .stat-icon {
            font-size: 30px;
        }

        .stat-card h6 {
            color: #64748B;
            margin-top: 12px;
        }

        .stat-card h2 {
            color: #0F172A;
            font-weight: bold;
            margin-bottom: 0;
        }

        .overview-box {
            background-color: white;
            border-radius: 12px;
            padding: 25px;
        }

        .progress {
            height: 12px;
        }

        @media (max-width: 767px) {

            .sidebar {
                min-height: auto;
            }
        }

    </style>

</head>

<body>

    <!-- Admin Header -->

    <header class="admin-header p-3">

        <div class="container-fluid d-flex
                    justify-content-between align-items-center">

            <div>

                <span class="brand">BidSphere</span>

                <span class="ms-2 d-none d-sm-inline">
                    Admin Panel
                </span>

            </div>

            <form action="${pageContext.request.contextPath}/logout"
                  method="post">

                <button class="btn btn-outline-light"
                        type="submit">

                    <i class="bi bi-box-arrow-right"></i>
                    Logout

                </button>

            </form>

        </div>

    </header>

    <div class="container-fluid">

        <div class="row">

            <!-- Sidebar -->

            <aside class="col-12 col-md-3 col-lg-2 sidebar p-3">

                <a href="${pageContext.request.contextPath}/admin-dashboard"
                   class="active">

                    <i class="bi bi-speedometer2 me-2"></i>
                    Dashboard

                </a>

                <span class="disabled-link">

                    <i class="bi bi-people me-2"></i>
                    Manage Users

                    <small>(Soon)</small>

                </span>

                <span class="disabled-link">

                    <i class="bi bi-hammer me-2"></i>
                    Manage Auctions

                    <small>(Soon)</small>

                </span>

                <a href="${pageContext.request.contextPath}/index.jsp">

                    <i class="bi bi-house me-2"></i>
                    Home

                </a>

                <a href="${pageContext.request.contextPath}/dashboard.jsp">

                    <i class="bi bi-person-circle me-2"></i>
                    User Dashboard

                </a>

            </aside>

            <!-- Main Content -->

            <main class="col-12 col-md-9 col-lg-10 p-4">

                <h2 class="fw-bold">
                    Admin Dashboard
                </h2>

                <p class="text-secondary mb-4">
                    Welcome, Administrator.
                    Monitor and manage BidSphere.
                </p>

                <!-- Statistics Cards -->

                <div class="row g-4">

                    <!-- Total Users -->

                    <div class="col-12 col-sm-6 col-xl-3">

                        <div class="stat-card">

                            <i class="bi bi-people-fill
                                      stat-icon text-primary"></i>

                            <h6>Total Users</h6>

                            <h2><%= dashboard.getTotalUsers() %></h2>

                        </div>

                    </div>

                    <!-- Active Users -->

                    <div class="col-12 col-sm-6 col-xl-3">

                        <div class="stat-card">

                            <i class="bi bi-person-check-fill
                                      stat-icon text-success"></i>

                            <h6>Active Users</h6>

                            <h2><%= dashboard.getActiveUsers() %></h2>

                        </div>

                    </div>

                    <!-- Blocked Users -->

                    <div class="col-12 col-sm-6 col-xl-3">

                        <div class="stat-card">

                            <i class="bi bi-person-x-fill
                                      stat-icon text-danger"></i>

                            <h6>Blocked Users</h6>

                            <h2><%= dashboard.getBlockedUsers() %></h2>

                        </div>

                    </div>

                    <!-- Total Auctions -->

                    <div class="col-12 col-sm-6 col-xl-3">

                        <div class="stat-card">

                            <i class="bi bi-hammer
                                      stat-icon text-primary"></i>

                            <h6>Total Auctions</h6>

                            <h2><%= dashboard.getTotalAuctions() %></h2>

                        </div>

                    </div>

                    <!-- Active Auctions -->

                    <div class="col-12 col-sm-6 col-xl-3">

                        <div class="stat-card">

                            <i class="bi bi-activity
                                      stat-icon text-success"></i>

                            <h6>Active Auctions</h6>

                            <h2><%= dashboard.getActiveAuctions() %></h2>

                        </div>

                    </div>

                    <!-- Pending Auctions -->

                    <div class="col-12 col-sm-6 col-xl-3">

                        <div class="stat-card">

                            <i class="bi bi-clock-history
                                      stat-icon text-warning"></i>

                            <h6>Pending Auctions</h6>

                            <h2><%= dashboard.getPendingAuctions() %></h2>

                        </div>

                    </div>

                    <!-- Ended Auctions -->

                    <div class="col-12 col-sm-6 col-xl-3">

                        <div class="stat-card">

                            <i class="bi bi-check-circle-fill
                                      stat-icon text-secondary"></i>

                            <h6>Ended Auctions</h6>

                            <h2><%= dashboard.getEndedAuctions() %></h2>

                        </div>

                    </div>

                    <!-- Cancelled Auctions -->

                    <div class="col-12 col-sm-6 col-xl-3">

                        <div class="stat-card">

                            <i class="bi bi-x-circle-fill
                                      stat-icon text-danger"></i>

                            <h6>Cancelled Auctions</h6>

                            <h2><%= dashboard.getCancelledAuctions() %></h2>

                        </div>

                    </div>

                    <!-- Total Bids -->

                    <div class="col-12 col-sm-6 col-xl-3">

                        <div class="stat-card">

                            <i class="bi bi-cash-stack
                                      stat-icon text-success"></i>

                            <h6>Total Bids</h6>

                            <h2><%= dashboard.getTotalBids() %></h2>

                        </div>

                    </div>

                    <!-- Total Categories -->

                    <div class="col-12 col-sm-6 col-xl-3">

                        <div class="stat-card">

                            <i class="bi bi-grid-fill
                                      stat-icon text-info"></i>

                            <h6>Total Categories</h6>

                            <h2><%= dashboard.getTotalCategories() %></h2>

                        </div>

                    </div>

                </div>

                <!-- Auction Overview -->

                <div class="overview-box shadow-sm mt-4">

                    <h4 class="fw-bold mb-4">
                        Auction Overview
                    </h4>

                    <!-- Active -->

                    <div class="d-flex justify-content-between mb-2">

                        <span>Active Auctions</span>

                        <strong>
                            <%= dashboard.getActiveAuctions() %>
                        </strong>

                    </div>

                    <div class="progress mb-4">

                        <div class="progress-bar bg-success"
                             style="width: <%= activePercentage %>%">
                        </div>

                    </div>

                    <!-- Pending -->

                    <div class="d-flex justify-content-between mb-2">

                        <span>Pending Auctions</span>

                        <strong>
                            <%= dashboard.getPendingAuctions() %>
                        </strong>

                    </div>

                    <div class="progress mb-4">

                        <div class="progress-bar bg-warning"
                             style="width: <%= pendingPercentage %>%">
                        </div>

                    </div>

                    <!-- Ended -->

                    <div class="d-flex justify-content-between mb-2">

                        <span>Ended Auctions</span>

                        <strong>
                            <%= dashboard.getEndedAuctions() %>
                        </strong>

                    </div>

                    <div class="progress mb-4">

                        <div class="progress-bar bg-secondary"
                             style="width: <%= endedPercentage %>%">
                        </div>

                    </div>

                    <!-- Cancelled -->

                    <div class="d-flex justify-content-between mb-2">

                        <span>Cancelled Auctions</span>

                        <strong>
                            <%= dashboard.getCancelledAuctions() %>
                        </strong>

                    </div>

                    <div class="progress">

                        <div class="progress-bar bg-danger"
                             style="width: <%= cancelledPercentage %>%">
                        </div>

                    </div>

                </div>

                <footer class="text-center text-secondary mt-4">

                    BidSphere Admin Panel

                </footer>

            </main>

        </div>

    </div>

</body>

</html>