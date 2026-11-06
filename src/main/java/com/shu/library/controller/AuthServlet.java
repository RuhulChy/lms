package com.shu.library.controller;

import java.io.IOException;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.mindrot.jbcrypt.BCrypt;

import com.shu.library.dao.UserDAO;
import com.shu.library.dao.UserDAOImpl;
import com.shu.library.dto.User;

@WebServlet({ "/login", "/logout" })
public class AuthServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	private final UserDAO userDAO = new UserDAOImpl();

	private boolean inputValidation(HttpServletRequest req, HttpServletResponse resp, String name, String password)
			throws ServletException, IOException {
		// input check

		if (name == null || name.trim().isEmpty()) {
			req.setAttribute("error", "Username cannot be empty.");
			req.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(req, resp);
			return false;
		}

		// input check

		if (password == null || password.isEmpty()) {
			req.setAttribute("error", "Password cannot be empty.");
			req.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(req, resp);
			return false;
		}

		return true;

	}

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

		if (req.getServletPath().equals("/login")) {
			req.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(req, resp);
			return;
		}

		HttpSession session = req.getSession(false);
		if (session != null) {
			session.invalidate();
		}

		resp.sendRedirect(req.getContextPath() + "/login");
	}

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

		req.setCharacterEncoding("UTF-8");

		if (req.getServletPath().equals("/login")) {

			String name = req.getParameter("name");
			String password = req.getParameter("password");

			if (!inputValidation(req, resp, name, password)) {
				return;
			}
			name = name.trim();

			User user;

			try {
				user = userDAO.findByName(name);
			} catch (SQLException e) {
				throw new ServletException("Could not login", e);
			}

			if (user == null || !BCrypt.checkpw(password, user.getPasswordHash())) {

				req.setAttribute("error", "Invalid Username or Password.");
				req.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(req, resp);
				return;

			}

			HttpSession session = req.getSession();
			req.changeSessionId();
			session.setAttribute("user", user);

			resp.sendRedirect(req.getContextPath() + "/books");

			return;
		}

	}

}
