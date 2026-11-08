package com.shu.library.controller;

import java.io.IOException;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.shu.library.dao.BookDAO;
import com.shu.library.dao.BookDAOImpl;
import com.shu.library.dao.IssueDAO;
import com.shu.library.dao.IssueDAOImpl;
import com.shu.library.dao.MemberDAO;
import com.shu.library.dao.MemberDAOImpl;
import com.shu.library.dto.User;

@WebServlet({ "/issue", "/return" })
public class IssueServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	private final IssueDAO issueDAO = new IssueDAOImpl();
	private final BookDAO bookDAO = new BookDAOImpl();
	private final MemberDAO memberDAO = new MemberDAOImpl();

	// returns null when the parameter is missing or not a whole number
	private Integer parseId(String param) {
		if (param == null) {
			return null;
		}
		try {
			return Integer.parseInt(param.trim());
		} catch (NumberFormatException e) {
			return null;
		}
	}

	// loads the dropdown data and forwards to the issue form (error may be null)
	private void showIssueForm(HttpServletRequest req, HttpServletResponse resp, String error)
			throws ServletException, IOException {

		try {
			req.setAttribute("books", bookDAO.findAvailable());
			req.setAttribute("members", memberDAO.findAll());
		} catch (SQLException e) {
			throw new ServletException("Could not load the issue form", e);
		}

		if (error != null) {
			req.setAttribute("error", error);
		}
		req.getRequestDispatcher("/WEB-INF/views/issue.jsp").forward(req, resp);
	}

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

		if (req.getServletPath().equals("/return")) {
			try {
				req.setAttribute("issues", issueDAO.findOutstanding());
			} catch (SQLException e) {
				throw new ServletException("Could not load the issued books", e);
			}
			req.getRequestDispatcher("/WEB-INF/views/return.jsp").forward(req, resp);
			return;
		}

		showIssueForm(req, resp, null);
	}

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

		req.setCharacterEncoding("UTF-8");

		if (req.getServletPath().equals("/return")) {

			Integer issueId = parseId(req.getParameter("issueId"));
			if (issueId != null) {
				try {
					issueDAO.returnBook(issueId);
				} catch (SQLException e) {
					throw new ServletException("Could not record the return", e);
				}
			}

			resp.sendRedirect(req.getContextPath() + "/return");
			return;
		}

		// /issue
		Integer bookId = parseId(req.getParameter("bookId"));
		Integer memberId = parseId(req.getParameter("memberId"));

		if (bookId == null || memberId == null) {
			showIssueForm(req, resp, "Please choose a book and a member.");
			return;
		}

		// the librarian comes from the session, never from the form
		HttpSession session = req.getSession(false);
		User user = (session == null) ? null : (User) session.getAttribute("user");
		if (user == null) {
			resp.sendRedirect(req.getContextPath() + "/login");
			return;
		}

		boolean issued;
		try {
			issued = issueDAO.issueBook(bookId, memberId, user.getId());
		} catch (SQLException e) {
			if (e.getErrorCode() == 1452) { // foreign key failed: unknown book or member
				showIssueForm(req, resp, "That book or member does not exist.");
				return;
			}
			throw new ServletException("Could not issue the book", e);
		}

		if (!issued) {
			showIssueForm(req, resp, "No copies of that book are left.");
			return;
		}

		resp.sendRedirect(req.getContextPath() + "/return");
	}
}
