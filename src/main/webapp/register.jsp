<%@ page language="java"
    contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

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
    String error = (String) request.getAttribute("error");

    String name = (String) request.getAttribute("name");

    String email = (String) request.getAttribute("email");
%>

<!DOCTYPE html>
<html lang="en">

<head>

    <meta charset="UTF-8">

    <meta name="viewport"
          content="width=device-width, initial-scale=1.0">

    <title>Register | BidSphere</title>

    <link rel="stylesheet"
          href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css">

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/CSS/style.css">

</head>

<body>

    <%@ include file="includes/header.jsp" %>

    <section class="register-section py-5">

        <div class="container">

            <div class="row justify-content-center">

                <div class="col-12 col-md-8 col-lg-5">

                    <div class="register-box bg-white p-4 p-md-5
                                shadow rounded-4">

                        <h2 class="text-center fw-bold">
                            Create Account
                        </h2>

                        <p class="text-center text-secondary mb-4">
                            Join BidSphere and start bidding.
                        </p>

                        <!-- Registration Error Message -->

                        <% if (error != null) { %>

                            <div class="alert alert-danger" role="alert">

                                <%=escapeHtml(error)%>

                            </div>

                        <% } %>

                        <!-- Registration Form -->

                        <form action="${pageContext.request.contextPath}/register"
                              method="post">

                            <!-- Full Name -->

                            <div class="mb-3">

                                <label for="name" class="form-label">
                                    Full Name
                                </label>

                                <input type="text"
                                       class="form-control"
                                       id="name"
                                       name="name"
                                       value="<%=escapeHtml(name)%>"
                                       placeholder="Enter your full name"
                                       maxlength="100"
                                       autocomplete="name"
                                       required>

                            </div>

                            <!-- Email -->

                            <div class="mb-3">

                                <label for="email" class="form-label">
                                    Email Address
                                </label>

                                <input type="email"
                                       class="form-control"
                                       id="email"
                                       name="email"
                                       value="<%=escapeHtml(email)%>"
                                       placeholder="Enter your email"
                                       maxlength="150"
                                       autocomplete="email"
                                       required>

                            </div>

                            <!-- Password -->

                            <div class="mb-3">

                                <label for="password" class="form-label">
                                    Password
                                </label>

                                <input type="password"
                                       class="form-control"
                                       id="password"
                                       name="password"
                                       placeholder="Enter your password"
                                       minlength="8"
                                       maxlength="128"
                                       autocomplete="new-password"
                                       required>

                            </div>

                            <!-- Confirm Password -->

                            <div class="mb-4">

                                <label for="confirmPassword"
                                       class="form-label">
                                    Confirm Password
                                </label>

                                <input type="password"
                                       class="form-control"
                                       id="confirmPassword"
                                       name="confirmPassword"
                                       placeholder="Confirm your password"
                                       minlength="8"
                                       maxlength="128"
                                       autocomplete="new-password"
                                       required>

                            </div>

                            <!-- Submit Button -->

                            <button type="submit"
                                    class="btn register-btn w-100 py-2">

                                Create Account

                            </button>

                        </form>

                        <p class="text-center mt-4 mb-0">

                            Already have an account?

                            <a href="${pageContext.request.contextPath}/login.jsp">
                                Login
                            </a>

                        </p>

                    </div>

                </div>

            </div>

        </div>

    </section>

    <%@ include file="includes/footer.jsp" %>

</body>

</html>