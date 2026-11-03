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

@WebServlet("/books")
public class BookServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
    
	BookDAO bookDAO = new BookDAOImpl();
	
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    	List<Book> books;
    	try {
			books = bookDAO.findAll();
		} catch (SQLException e) {
			throw new ServletException(e);
		}
    	
    	req.setAttribute("books", books);
    	req.getRequestDispatcher("/WEB-INF/views/book-list.jsp").forward(req, resp);
    }
}
