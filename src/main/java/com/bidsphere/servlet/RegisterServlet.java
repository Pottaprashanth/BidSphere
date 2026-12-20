package com.bidsphere.servlet;

import java.io.IOException;
import java.sql.SQLException;

import com.bidsphere.service.UserService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private UserService service = new UserService();

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        String confirmPassword = request.getParameter("confirmPassword");

        try {

            String result = service.registerUser(
                    name,
                    email,
                    password,
                    confirmPassword
            );

            if ("SUCCESS".equals(result)) {

                response.sendRedirect(
                        request.getContextPath()
                        + "/login.jsp?registered=1"
                );

                return;

            } else {

                request.setAttribute("error", result);
                request.setAttribute("name", name);
                request.setAttribute("email", email);

                request.getRequestDispatcher("/register.jsp")
                       .forward(request, response);

            }

        } catch (SQLException | ClassNotFoundException e) {

            throw new ServletException(
                    "Unable to complete registration", e
            );
        }
    }
}
