package com.bidsphere.servlet;

import java.io.IOException;
import java.sql.SQLException;

import com.bidsphere.model.AdminDashboard;
import com.bidsphere.model.User;
import com.bidsphere.dao.UserDao;
import com.bidsphere.daoimpl.UserDaoImpl;
import com.bidsphere.service.AdminService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/admin-dashboard")
public class AdminDashboardServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private AdminService service = new AdminService();

    private UserDao userDao = new UserDaoImpl();

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        // Check whether the user is logged in

        if (session == null ||
                session.getAttribute("userId") == null) {

            response.sendRedirect(
                    request.getContextPath() + "/login.jsp");

            return;
        }

        // Check the session role

        String role = (String) session.getAttribute("userRole");

        if (!"ADMIN".equals(role)) {

            response.sendError(
                    HttpServletResponse.SC_FORBIDDEN,
                    "Only administrators can access this page");

            return;
        }

        try {

            int userId = (Integer) session.getAttribute("userId");

            User user = userDao.getUserById(userId);

            // Verify current account status and role

            if (user == null ||
                    !"ACTIVE".equals(user.getStatus()) ||
                    !"ADMIN".equals(user.getRole())) {

                session.invalidate();

                response.sendError(
                        HttpServletResponse.SC_FORBIDDEN,
                        "Administrator access denied");

                return;
            }

            // Retrieve dashboard statistics

            AdminDashboard dashboard =
                    service.getDashboardStatistics();

            request.setAttribute("dashboard", dashboard);

            // Forward data to JSP

            request.getRequestDispatcher(
                    "/WEB-INF/views/admin-dashboard.jsp")
                    .forward(request, response);

        } catch (SQLException e) {

            throw new ServletException(
                    "Unable to load admin dashboard", e);
        }
    }
}