
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" %>

<%
    // Check whether the user is logged in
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
    </style>
</head>

<body>

    <header class="dashboard-header">
        <div class="container d-flex justify-content-between align-items-center">
            <h3 class="mb-0">BidSphere Dashboard</h3>
            
<div class="d-flex gap-2">

    <a href="<%= request.getContextPath() %>/index.jsp"
       class="btn btn-light">
        Home
    </a>

    <form action="<%= request.getContextPath() %>/logout"
          method="post"
          class="m-0">

        <button type="submit" class="btn btn-danger">
            Logout
        </button>

    </form>

</div>
            
        </div>
    </header>

    <main class="container mt-5">

        <h2>Welcome,
            <%= userName %>!
        </h2>

        <p class="text-muted">
            Manage your auctions and bidding activities.
        </p>

        <div class="row g-4 mt-3">

            <div class="col-md-4">
                <div class="card dashboard-card p-4">
                    <h5>My Profile</h5>
                    <p>Name: <%= userName %></p>
                    <p>Role: <%= userRole %></p>
                </div>
            </div>

            <div class="col-md-4">
                <div class="card dashboard-card p-4">
                    <h5>My Bids</h5>
                    <p>View your bidding history.</p>
                    
<a href="<%= request.getContextPath() %>/my-bids"
   class="btn btn-primary">
    My Bids
</a>
                    
                </div>
            </div>

            <div class="col-md-4">
                <div class="card dashboard-card p-4">
                   

<h5 class="card-title">My Auctions</h5>

<p class="card-text">
    Manage your listed auctions.
</p>

<div class="d-flex gap-2 flex-wrap">

    <a href="<%= request.getContextPath() %>/create-auction"
       class="btn btn-primary">
        Create Auction
    </a>

    <a href="<%= request.getContextPath() %>/my-auctions"
       class="btn btn-outline-primary">
        View My Auctions
    </a>
    
    
<a href="<%= request.getContextPath() %>/my-won-auctions"
   class="btn btn-success">
    My Won Auctions
</a>
    

</div>


                </div>
            </div>

        </div>

    </main>

</body>
</html>
