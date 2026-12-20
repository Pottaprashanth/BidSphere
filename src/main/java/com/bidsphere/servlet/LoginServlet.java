package com.bidsphere.servlet;

import java.io.IOException;
import java.sql.SQLException;

import com.bidsphere.model.User;
import com.bidsphere.service.UserService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private UserService userService = new UserService();

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String email = request.getParameter("email");
        String password = request.getParameter("password");

        try {

            User user = userService.loginUser(email, password);

            if (user != null) {

                // Invalidate old session, if present
                HttpSession oldSession = request.getSession(false);

                if (oldSession != null) {
                    oldSession.invalidate();
                }

                // Create new session
                HttpSession session = request.getSession();

                session.setAttribute("userId", user.getId());
                session.setAttribute("userName", user.getName());
                session.setAttribute("userRole", user.getRole());

                // Session expires after 30 minutes of inactivity
                session.setMaxInactiveInterval(30 * 60);

                response.sendRedirect(
                    request.getContextPath() + "/dashboard.jsp"
                );

            } else {

                request.setAttribute(
                    "error", "Invalid email or password"
                );

                request.getRequestDispatcher("/login.jsp")
                       .forward(request, response);
            }

        } catch (SQLException e) {

            throw new ServletException(
                "Database error during login", e
            );
        }
    }
}
