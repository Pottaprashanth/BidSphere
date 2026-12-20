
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
                   href="${pageContext.request.contextPath}/browse-auctions">
                    Browse Auctions
                </a>

                <% if (session.getAttribute("userId") != null) { %>

                    <a class="nav-link"
                       href="${pageContext.request.contextPath}/my-bids">
                        My Bids
                    </a>

                    <a class="nav-link"
                       href="${pageContext.request.contextPath}/my-won-auctions">
                        My Won Auctions
                    </a>

                <% } %>

                <a href="${pageContext.request.contextPath}/index.jsp#auctions">
                    Auctions
                </a>

                <a href="${pageContext.request.contextPath}/index.jsp#categories">
                    Categories
                </a>

                <a href="${pageContext.request.contextPath}/index.jsp#how-it-works">
                    How It Works
                </a>

            </nav>

            <div class="d-flex gap-2">

                <% if (session.getAttribute("userId") == null) { %>

                    <a href="${pageContext.request.contextPath}/login.jsp"
                       class="btn header-login-btn">
                        Login
                    </a>

                    <a href="${pageContext.request.contextPath}/register.jsp"
                       class="btn register-btn">
                        Register
                    </a>

                <% } else { %>

                    <a href="${pageContext.request.contextPath}/dashboard.jsp"
                       class="btn header-login-btn">
                        Dashboard
                    </a>

                    <a href="${pageContext.request.contextPath}/logout"
                       class="btn register-btn">
                        Logout
                    </a>

                <% } %>

            </div>

        </div>

    </div>

</header>
