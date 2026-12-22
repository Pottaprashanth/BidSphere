
<%@ page language="java"
    contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" %>

<%
    if (session.getAttribute("userId") == null) {

        response.sendRedirect(
                request.getContextPath() + "/login.jsp");

        return;
    }

    String error = (String) request.getAttribute("error");
%>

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

<!DOCTYPE html>
<html lang="en">

<head>

    <meta charset="UTF-8">

    <meta name="viewport"
          content="width=device-width, initial-scale=1.0">

    <title>Change Password | BidSphere</title>

    <link rel="stylesheet"
          href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css">

    <link rel="stylesheet"
          href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css">

    <style>

        body {
            background-color: #f4f6f9;
        }

        .password-card {
            max-width: 550px;
            margin: auto;
            border: none;
            border-radius: 15px;
        }

        .password-icon {
            width: 80px;
            height: 80px;
            background-color: #0d6efd;
            color: white;
            border-radius: 50%;
            display: flex;
            justify-content: center;
            align-items: center;
            font-size: 35px;
            margin: auto;
        }

    </style>

</head>

<body>

    <div class="container py-5">

        <div class="card password-card shadow-sm">

            <div class="card-body p-4">

                <!-- Page Heading -->

                <div class="text-center mb-4">

                    <div class="password-icon">

                        <i class="bi bi-shield-lock-fill"></i>

                    </div>

                    <h3 class="mt-3">Change Password</h3>

                    <p class="text-muted">

                        Keep your BidSphere account secure.

                    </p>

                </div>

                <hr>

                <!-- Error Message -->

                <% if (error != null) { %>

                    <div class="alert alert-danger">

                        <%= escapeHtml(error) %>

                    </div>

                <% } %>

                <!-- Change Password Form -->

                <form action="<%= request.getContextPath() %>/change-password"
                      method="post">

                    <!-- Current Password -->

                    <div class="mb-3">

                        <label for="currentPassword"
                               class="form-label">

                            Current Password

                        </label>

                        <div class="input-group">

                            <input type="password"
                                   id="currentPassword"
                                   name="currentPassword"
                                   class="form-control"
                                   placeholder="Enter current password"
                                   autocomplete="current-password"
                                   required>

                            <button type="button"
                                    class="btn btn-outline-secondary"
                                    aria-label="Show password"
                                    onclick="togglePassword('currentPassword', this)">

                                <i class="bi bi-eye"></i>

                            </button>

                        </div>

                    </div>

                    <!-- New Password -->

                    <div class="mb-3">

                        <label for="newPassword"
                               class="form-label">

                            New Password

                        </label>

                        <div class="input-group">

                            <input type="password"
                                   id="newPassword"
                                   name="newPassword"
                                   class="form-control"
                                   placeholder="Enter new password"
                                   autocomplete="new-password"
                                   minlength="8"
                                   maxlength="128"
                                   required>

                            <button type="button"
                                    class="btn btn-outline-secondary"
                                    aria-label="Show password"
                                    onclick="togglePassword('newPassword', this)">

                                <i class="bi bi-eye"></i>

                            </button>

                        </div>

                    </div>

                    <!-- Confirm Password -->

                    <div class="mb-3">

                        <label for="confirmPassword"
                               class="form-label">

                            Confirm New Password

                        </label>

                        <div class="input-group">

                            <input type="password"
                                   id="confirmPassword"
                                   name="confirmPassword"
                                   class="form-control"
                                   placeholder="Confirm new password"
                                   autocomplete="new-password"
                                   minlength="8"
                                   maxlength="128"
                                   required>

                            <button type="button"
                                    class="btn btn-outline-secondary"
                                    aria-label="Show password"
                                    onclick="togglePassword('confirmPassword', this)">

                                <i class="bi bi-eye"></i>

                            </button>

                        </div>

                    </div>

                    <!-- Password Requirements -->

                    <div class="bg-light rounded p-3 mb-3">

                        <h6>Password Requirements</h6>

                        <ul class="small text-muted mb-0">

                            <li>8 to 128 characters</li>

                            <li>Must differ from current password</li>

                            <li>New and confirm passwords must match</li>

                        </ul>

                    </div>

                    <!-- Submit Button -->

                    <button type="submit"
                            class="btn btn-primary w-100">

                        <i class="bi bi-shield-check"></i>

                        Change Password

                    </button>

                </form>

                <!-- Back to Profile -->

                <div class="text-center mt-3">

                    <a href="<%= request.getContextPath() %>/profile"
                       class="text-decoration-none">

                        <i class="bi bi-arrow-left"></i>

                        Back to My Profile

                    </a>

                </div>

            </div>

        </div>

    </div>

    <!-- Password Visibility JavaScript -->

    <script>

        function togglePassword(inputId, button) {

            let input = document.getElementById(inputId);

            let icon = button.querySelector("i");

            if (input.type === "password") {

                input.type = "text";

                icon.className = "bi bi-eye-slash";

                button.setAttribute("aria-label", "Hide password");

            } else {

                input.type = "password";

                icon.className = "bi bi-eye";

                button.setAttribute("aria-label", "Show password");

            }
        }

    </script>

</body>

</html>
