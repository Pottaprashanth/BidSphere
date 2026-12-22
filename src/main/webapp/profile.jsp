<%@ page language="java"
    contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="com.bidsphere.model.User"%>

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
    User user = (User) request.getAttribute("user");

    if (user == null) {

        response.sendRedirect(
                request.getContextPath() + "/profile");

        return;
    }

    String error = (String) request.getAttribute("error");

    String updated = request.getParameter("updated");
%>

<!DOCTYPE html>
<html lang="en">

<head>

    <meta charset="UTF-8">

    <meta name="viewport"
          content="width=device-width, initial-scale=1.0">

    <title>My Profile | BidSphere</title>

    <link rel="stylesheet"
          href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css">

    <link rel="stylesheet"
          href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css">

    <style>

        body {
            background-color: #f4f6f9;
        }

        .profile-card {
            max-width: 650px;
            margin: auto;
            border: none;
            border-radius: 15px;
        }

        .profile-icon {
            width: 90px;
            height: 90px;
            background-color: #0d6efd;
            color: white;
            border-radius: 50%;
            display: flex;
            justify-content: center;
            align-items: center;
            font-size: 45px;
            margin: auto;
        }

    </style>

</head>

<body>

    <div class="container py-5">

        <!-- Page Heading -->

        <div class="d-flex flex-wrap gap-2
                    justify-content-between
                    align-items-center mb-4">

            <h2>My Profile</h2>

            <a href="<%=request.getContextPath()%>/dashboard.jsp"
               class="btn btn-outline-secondary">

                <i class="bi bi-arrow-left"></i>
                Back to Dashboard

            </a>

        </div>

        <div class="card profile-card shadow-sm">

            <div class="card-body p-4">

                <!-- Profile Information -->

                <div class="text-center mb-4">

                    <div class="profile-icon">

                        <i class="bi bi-person-fill"></i>

                    </div>

                    <h3 class="mt-3">

                        <%=escapeHtml(user.getName())%>

                    </h3>

                    <p class="text-muted">
                        BidSphere Member
                    </p>

                    <% if ("ACTIVE".equals(user.getStatus())) { %>

                        <span class="badge bg-success">
                            ACTIVE
                        </span>

                    <% } else { %>

                        <span class="badge bg-secondary">

                            <%=escapeHtml(user.getStatus())%>

                        </span>

                    <% } %>

                </div>

                <hr>

                <!-- Success Message -->

                <% if ("1".equals(updated) && error == null) { %>

                    <div class="alert alert-success">

                        <i class="bi bi-check-circle-fill"></i>

                        Profile updated successfully!

                    </div>

                <% } %>

                <!-- Error Message -->

                <% if (error != null) { %>

                    <div class="alert alert-danger">

                        <%=escapeHtml(error)%>

                    </div>

                <% } %>

                <!-- Profile Update Form -->

                <form action="<%=request.getContextPath()%>/profile"
                      method="post">

                    <!-- Full Name -->

                    <div class="mb-3">

                        <label for="name" class="form-label">
                            Full Name
                        </label>

                        <input type="text"
                               id="name"
                               name="name"
                               class="form-control"
                               value="<%=escapeHtml(user.getName())%>"
                               maxlength="100"
                               required>

                    </div>

                    <!-- Email Address -->

                    <div class="mb-3">

                        <label for="email" class="form-label">
                            Email Address
                        </label>

                        <input type="email"
                               id="email"
                               name="email"
                               class="form-control"
                               value="<%=escapeHtml(user.getEmail())%>"
                               maxlength="150"
                               required>

                    </div>

                    <div class="row">

                        <!-- Account Role -->

                        <div class="col-md-6 mb-3">

                            <label class="form-label">
                                Account Role
                            </label>

                            <input type="text"
                                   class="form-control"
                                   value="<%=escapeHtml(user.getRole())%>"
                                   readonly>

                        </div>

                        <!-- Account Status -->

                        <div class="col-md-6 mb-3">

                            <label class="form-label">
                                Account Status
                            </label>

                            <input type="text"
                                   class="form-control"
                                   value="<%=escapeHtml(user.getStatus())%>"
                                   readonly>

                        </div>

                    </div>

                    <!-- Submit Button -->

                    <button type="submit"
                            class="btn btn-primary w-100 mt-3">

                        <i class="bi bi-check-lg"></i>

                        Save Changes

                    </button>

                </form>

                <!-- Account Security Section -->

                <hr class="my-4">

                <div class="d-flex flex-wrap gap-3
                            justify-content-between
                            align-items-center">

                    <div>

                        <h5>
                            <i class="bi bi-shield-lock"></i>
                            Account Security
                        </h5>

                        <p class="text-muted mb-0">

                            Manage your account password.

                        </p>

                    </div>

                    <a href="<%=request.getContextPath()%>/change-password"
                       class="btn btn-outline-primary">

                        <i class="bi bi-key-fill"></i>

                        Change Password

                    </a>

                </div>

            </div>

        </div>

    </div>

</body>

</html>
