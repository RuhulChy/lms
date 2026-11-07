package com.shu.library.controller;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.shu.library.dao.BookDAOImpl;
import com.shu.library.dto.Book;
import com.shu.library.dao.BookDAO;

@WebServlet({ "/books", "/books/new", "/books/add", "/books/edit", "/books/update", "/books/delete", "" })
public class BookServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	private final BookDAO bookDAO = new BookDAOImpl();

	private boolean inputValidation(HttpServletRequest req, HttpServletResponse resp, Book b)
			throws ServletException, IOException {
		// input check
		String title = req.getParameter("title");
		if (title == null || title.trim().isEmpty()) {
			req.setAttribute("error", "Title cannot be empty.");
			req.getRequestDispatcher("/WEB-INF/views/book-form.jsp").forward(req, resp);
			return false;
		}
		b.setTitle(title.trim());

		// input check
		String author = req.getParameter("author");
		if (author == null || author.trim().isEmpty()) {
			req.setAttribute("error", "Author cannot be empty.");
			req.getRequestDispatcher("/WEB-INF/views/book-form.jsp").forward(req, resp);
			return false;
		}
		b.setAuthor(author.trim());

		// input check
		String isbn = req.getParameter("isbn");
		if (isbn == null || isbn.trim().isEmpty()) {
			req.setAttribute("error", "ISBN cannot be empty.");
			req.getRequestDispatcher("/WEB-INF/views/book-form.jsp").forward(req, resp);
			return false;
		}
		b.setIsbn(isbn.trim());

		// input check
		String copiesParam = req.getParameter("totalCopies");
		int totalCopies;

		if (copiesParam == null) {
			req.setAttribute("error", "Total copies is required.");
			req.getRequestDispatcher("/WEB-INF/views/book-form.jsp").forward(req, resp);
			return false;
		}

		try {
			totalCopies = Integer.parseInt(copiesParam.trim());
		} catch (NumberFormatException e) {
			req.setAttribute("error", "Total copies must be a whole number.");
			req.getRequestDispatcher("/WEB-INF/views/book-form.jsp").forward(req, resp);
			return false;
		}

		if (totalCopies < 1) {
			req.setAttribute("error", "Total copies cannot be less than 1.");
			req.getRequestDispatcher("/WEB-INF/views/book-form.jsp").forward(req, resp);
			return false;
		}
		b.setTotalCopies(totalCopies);
		return true;
	}

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		if (req.getServletPath().equals("")) {
			resp.sendRedirect(req.getContextPath() + "/books");
			return;
		}
		
		if (req.getServletPath().equals("/books/new")) {
			req.getRequestDispatcher("/WEB-INF/views/book-form.jsp").forward(req, resp);
			return;
		}

		if (req.getServletPath().equals("/books/edit")) {

			String idParam = req.getParameter("id");
			int id;
			Book b;

			if (idParam == null) {

				resp.sendRedirect(req.getContextPath() + "/books");
				return;
			}

			try {
				id = Integer.parseInt(idParam.trim());
			} catch (NumberFormatException e) {

				resp.sendRedirect(req.getContextPath() + "/books");
				return;
			}

			try {
				b = bookDAO.findById(id);
			} catch (SQLException e) {
				throw new ServletException("No such book", e);
			}

			if (b == null) {
				resp.sendRedirect(req.getContextPath() + "/books");
				return;
			}

			req.setAttribute("book", b);
			req.getRequestDispatcher("/WEB-INF/views/book-form.jsp").forward(req, resp);
			return;
		}

		List<Book> books;
		try {
			books = bookDAO.findAll();
		} catch (SQLException e) {
			throw new ServletException("Could not load books", e);
		}

		req.setAttribute("books", books);
		req.getRequestDispatcher("/WEB-INF/views/book-list.jsp").forward(req, resp);

	}

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

		req.setCharacterEncoding("UTF-8");

		if (req.getServletPath().equals("/books/update")) {

			String idParam = req.getParameter("id");
			int id;
			
			if (idParam == null) {

				resp.sendRedirect(req.getContextPath() + "/books");
				return;
			}

			try {
				id = Integer.parseInt(idParam.trim());
			} catch (NumberFormatException e) {

				resp.sendRedirect(req.getContextPath() + "/books");
				return;
			}
			
			Book b = new Book();
			b.setId(id);
			req.setAttribute("book", b);
			
			if (!inputValidation(req, resp, b)) {
			    return;
			}

			

			try {
				bookDAO.update(b);
			} catch (SQLException e) {
				if(e.getErrorCode() == 1062) {
					req.setAttribute("error", "A book with this ISBN already exists.");
					req.getRequestDispatcher("/WEB-INF/views/book-form.jsp").forward(req, resp);
					return;
				}
				throw new ServletException("Could not update the book", e);
			}

			resp.sendRedirect(req.getContextPath() + "/books");

			return;

		}

		if (req.getServletPath().equals("/books/delete")) {

			String idParam = req.getParameter("id");
			int id;

			if (idParam == null) {

				resp.sendRedirect(req.getContextPath() + "/books");
				return;
			}

			try {
				id = Integer.parseInt(idParam.trim());
			} catch (NumberFormatException e) {

				resp.sendRedirect(req.getContextPath() + "/books");
				return;
			}

			try {
				bookDAO.delete(id);
			} catch (SQLException e) {
				if(e.getErrorCode() == 1451) {
					req.setAttribute("error", "This book has issue records and can’t be deleted.");
					try {
						List<Book> books = bookDAO.findAll();
						req.setAttribute("books", books);
						req.getRequestDispatcher("/WEB-INF/views/book-list.jsp").forward(req, resp);
						return;
					} catch (SQLException e2) {
						throw new ServletException("Could not re-fetch the books",e2);
					}
				}
				else {
					throw new ServletException("Could not delete the book", e);
				}
			}

			resp.sendRedirect(req.getContextPath() + "/books");

			return;

		}

		Book b = new Book();
		if (!inputValidation(req, resp, b)) {
		    return;
		}
		
		try {
			bookDAO.add(b);
		} catch (SQLException e) {
			throw new ServletException("Could not add the book", e);
		}

		resp.sendRedirect(req.getContextPath() + "/books");
	}
}
