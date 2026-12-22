package com.bidsphere.servlet;

import java.io.IOException;
import java.sql.SQLException;

import com.bidsphere.service.ChangePasswordService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/change-password")
public class ChangePasswordServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private ChangePasswordService service =
            new ChangePasswordService();

    // Display Change Password page

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null ||
                session.getAttribute("userId") == null) {

            response.sendRedirect(
                    request.getContextPath() + "/login.jsp");

            return;
        }

        request.getRequestDispatcher("/change-password.jsp")
               .forward(request, response);
    }

    // Process Change Password request

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        HttpSession session = request.getSession(false);

        // Check whether user is logged in

        if (session == null ||
                session.getAttribute("userId") == null) {

            response.sendRedirect(
                    request.getContextPath() + "/login.jsp");

            return;
        }

        // Retrieve logged-in user ID

        int userId = (Integer) session.getAttribute("userId");

        // Retrieve form data

        String currentPassword =
                request.getParameter("currentPassword");

        String newPassword =
                request.getParameter("newPassword");

        String confirmPassword =
                request.getParameter("confirmPassword");

        try {

            String result = service.changePassword(
                    userId,
                    currentPassword,
                    newPassword,
                    confirmPassword);

            if ("SUCCESS".equals(result)) {

                // Invalidate current session

                session.invalidate();

                // Redirect to login page

                response.sendRedirect(
                        request.getContextPath()
                        + "/login.jsp?passwordChanged=1");

                return;

            } else {

                request.setAttribute("error", result);

                request.getRequestDispatcher(
                        "/change-password.jsp")
                       .forward(request, response);
            }

        } catch (SQLException e) {

            throw new ServletException(
                    "Unable to change password", e);
        }
    }
}
