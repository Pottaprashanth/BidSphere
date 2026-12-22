package com.bidsphere.servlet;

import java.io.IOException;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;

import com.bidsphere.model.User;
import com.bidsphere.service.UserProfileService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/profile")
public class ProfileServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private UserProfileService profileService =
            new UserProfileService();

    // Display user profile
    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        // Check login
        if (session == null ||
                session.getAttribute("userId") == null) {

            response.sendRedirect(
                    request.getContextPath() + "/login.jsp");

            return;
        }

        int userId = (Integer) session.getAttribute("userId");

        try {

            User user = profileService.getUserProfile(userId);

            if (user == null) {

                session.invalidate();

                response.sendRedirect(
                        request.getContextPath() + "/login.jsp");

                return;
            }

            request.setAttribute("user", user);

            request.getRequestDispatcher("/profile.jsp")
                    .forward(request, response);

        } catch (SQLException e) {

            throw new ServletException(
                    "Unable to load user profile", e);
        }
    }

    // Update user profile
    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        HttpSession session = request.getSession(false);

        // Check login
        if (session == null ||
                session.getAttribute("userId") == null) {

            response.sendRedirect(
                    request.getContextPath() + "/login.jsp");

            return;
        }

        int userId = (Integer) session.getAttribute("userId");

        String name = request.getParameter("name");
        String email = request.getParameter("email");

        try {

            boolean updated = profileService.updateProfile(
                    userId, name, email);

            if (updated) {

                // Update session name
                session.setAttribute("userName", name.trim());

                response.sendRedirect(
                        request.getContextPath()
                        + "/profile?updated=1");

            } else {

                request.setAttribute("error",
                        "Unable to update profile");

                doGet(request, response);
            }

        } catch (IllegalArgumentException e) {

            request.setAttribute("error", e.getMessage());

            doGet(request, response);

        } catch (SQLIntegrityConstraintViolationException e) {

            request.setAttribute("error",
                    "Email already exists");

            doGet(request, response);

        } catch (SQLException e) {

            throw new ServletException(
                    "Unable to update user profile", e);
        }
    }
}
