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

@WebServlet({"/books", "/books/new", "/books/add"})
public class BookServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
	BookDAO bookDAO = new BookDAOImpl();
	
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    	
    	if(req.getServletPath().equals("/books/new")) {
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
    	Book b = new Book();
    	
    	//input check
    	String title = req.getParameter("title");
    	if(title == null || title.trim().isEmpty()) {
    		req.setAttribute("error", "Title cannot be empty.");
    		req.getRequestDispatcher("/WEB-INF/views/book-form.jsp").forward(req, resp);
    		return;
    	}
    	b.setTitle(title.trim());
    	
    	//input check
    	String author = req.getParameter("author");
    	if(title == null || title.trim().isEmpty()) {
    		req.setAttribute("error", "Author cannot be empty.");
    		req.getRequestDispatcher("/WEB-INF/views/book-form.jsp").forward(req, resp);
    		return;
    	}
    	b.setAuthor(author.trim());
    	
    	//input check
    	String isbn = req.getParameter("isbn");
    	if(title == null || title.trim().isEmpty()) {
    		req.setAttribute("error", "ISBN cannot be empty.");
    		req.getRequestDispatcher("/WEB-INF/views/book-form.jsp").forward(req, resp);
    		return;
    	}
    	b.setIsbn(isbn.trim());
    	
    	//input check
    	String copiesParam = req.getParameter("totalCopies");
    	int totalCopies;

    	if (copiesParam == null) {
    	    req.setAttribute("error", "Total copies is required.");
    	    req.getRequestDispatcher("/WEB-INF/views/book-form.jsp").forward(req, resp);
    	    return;
    	}

    	try {
    	    totalCopies = Integer.parseInt(copiesParam.trim());
    	} catch (NumberFormatException e) {
    	    req.setAttribute("error", "Total copies must be a whole number.");
    	    req.getRequestDispatcher("/WEB-INF/views/book-form.jsp").forward(req, resp);
    	    return;
    	}

    	if (totalCopies < 1) {
    	    req.setAttribute("error", "Total copies cannot be less than 1.");
    	    req.getRequestDispatcher("/WEB-INF/views/book-form.jsp").forward(req, resp);
    	    return;
    	}
    	b.setTotalCopies(totalCopies);
    	
    	try {
    		bookDAO.add(b);
    	}
    	catch (SQLException e)
    	{
    		throw new ServletException("Could not add the book", e);
    	}
    	
    	resp.sendRedirect(req.getContextPath()+"/books");
    }
}
