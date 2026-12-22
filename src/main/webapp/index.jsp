<%@ page language="java"
    contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>

<head>

    <meta charset="UTF-8">

    <meta name="viewport"
          content="width=device-width, initial-scale=1.0">

    <title>BidSphere | Online Auction System</title>

    <link rel="stylesheet"
          href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css">

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/CSS/style.css">

</head>

<body>

    <%@ include file="includes/header.jsp" %>



<section class="hero-section">

    <div class="container">

        <div class="row align-items-center g-5">

            <!-- Left Section -->

            <div class="col-12 col-lg-7">

                <p class="hero-label">ONLINE AUCTION PLATFORM</p>

                <h1 class="hero-heading">
                    Discover. Bid.
                    <br>
                    <span>Win.</span>
                </h1>

                <p class="hero-description">
                    Explore unique products, place your bids
                    and compete to win your favourite items.
                </p>

                <div class="d-flex gap-3 flex-wrap mt-4">

                    <a href="#auctions"
                       class="btn explore-btn px-4 py-3">
                        Explore Auctions
                    </a>

                    <a href="#how-it-works"
                       class="btn btn-outline-light px-4 py-3">
                        How It Works
                    </a>

                </div>

            </div>

            <!-- Right Section -->

            <div class="col-12 col-lg-5">

                <div class="auction-preview p-4">

                    <div class="d-flex justify-content-between
                                align-items-center">

                        <h5 class="mb-0">Featured Auction</h5>

                        <span class="live-badge">● LIVE</span>

                    </div>

                    <hr>

                    <h3>Apple iPhone 15 Pro</h3>

                    <p class="text-secondary">
                        Electronics
                    </p>
`
                    <p class="mb-1">Current Bid</p>

                    <h2 class="bid-price">₹45,000</h2>

                    <div class="d-flex justify-content-between mt-4">

                        <span>24 Bids</span>

                        <span>Ends in 02h 30m</span>

                    </div>

                </div>

            </div>

        </div>

    </div>

</section>
<%
    pageContext.include("/categories");
%>
<%@ include file="includes/featuredAuctions.jsp" %>
    <%@ include file="includes/howitworks.jsp" %>
        <%@ include file="includes/footer.jsp" %>
</body>

</html>