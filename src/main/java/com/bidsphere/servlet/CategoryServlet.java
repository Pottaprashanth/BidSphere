package com.bidsphere.servlet;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import com.bidsphere.dao.CategoryDao;
import com.bidsphere.daoimpl.CategoryDaoImpl;
import com.bidsphere.model.Category;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


@WebServlet("/categories")
public class CategoryServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		try {
			 CategoryDao dao = new CategoryDaoImpl();

	            List<Category> list = dao.getAllCategories();
	            
	            req.setAttribute("categories", list);
	            
	            RequestDispatcher rd=req.getRequestDispatcher("/includes/categories.jsp");
	            rd.include(req, resp);
		} catch (SQLException e) {
			throw new ServletException(e);
		}
	}

}
