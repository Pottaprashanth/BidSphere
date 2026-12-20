<header class="container-fluid custom-header">

    <div class="container">

        <div class="d-flex justify-content-between
                    align-items-center flex-wrap py-3 gap-3">

            <div>
                <h2 class="logo mb-0">
                    Bid<span>Sphere</span>
                </h2>
            </div>

            <nav class="d-flex align-items-center gap-4 flex-wrap">

                <a href="${pageContext.request.contextPath}/index.jsp">
                    Home
                </a>
<a class="nav-link"
   href="<%= request.getContextPath() %>/browse-auctions">
    Browse Auctions
</a>
<a class="nav-link"
   href="<%= request.getContextPath() %>/my-bids">
    My Bids
</a>
                <a href="#auctions">Auctions</a>

                <a href="#categories">Categories</a>

                <a href="#how-it-works">How It Works</a>

            </nav>

            <div class="d-flex gap-2">

                  <a href="${pageContext.request.contextPath}/login.jsp"
   class="btn header-login-btn">
    Login
</a>

                <a href="${pageContext.request.contextPath}/register.jsp"
   class="btn register-btn">

    Register

</a>

            </div>

        </div>

    </div>

</header>