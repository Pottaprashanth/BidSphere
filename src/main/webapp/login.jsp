<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" %>

<!DOCTYPE html>
<html lang="en">

<head>
    <meta charset="UTF-8">
    <meta name="viewport"
          content="width=device-width, initial-scale=1.0">

    <title>Login | BidSphere</title>

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
          rel="stylesheet">

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/CSS/style.css">
</head>

<body>

    <jsp:include page="/includes/header.jsp" />

    <section class="login-section py-5">

        <div class="container">

            <div class="row justify-content-center">

                <div class="col-12 col-md-8 col-lg-5">

                    <div class="login-box bg-white shadow p-4 p-md-5">

                        <h2 class="text-center mb-2">
                            Welcome Back
                        </h2>

                        <p class="text-center text-muted mb-4">
                            Login to continue bidding on BidSphere
                        </p>

                        <form action="${pageContext.request.contextPath}/login"
                              method="post">

                            <div class="mb-3">

                                <label for="email"
                                       class="form-label">
                                    Email Address
                                </label>

                                <input type="email"
                                       class="form-control"
                                       id="email"
                                       name="email"
                                       placeholder="Enter your email"
                                       autocomplete="email"
                                       maxlength="150"
                                       required>
                            </div>

                            <div class="mb-4">

                                <label for="password"
                                       class="form-label">
                                    Password
                                </label>

                                <input type="password"
                                       class="form-control"
                                       id="password"
                                       name="password"
                                       placeholder="Enter your password"
                                       autocomplete="current-password"
                                       required>
                            </div>

                            <button type="submit"
                                    class="btn login-btn w-100 py-3">
                                Login
                            </button>

                        </form>

                        <p class="text-center mt-4 mb-0">
                            Don't have an account?

                            <a href="${pageContext.request.contextPath}/register.jsp">
                                Register Now
                            </a>
                        </p>

                    </div>

                </div>

            </div>

        </div>

    </section>

    <jsp:include page="/includes/footer.jsp" />

</body>
</html>
