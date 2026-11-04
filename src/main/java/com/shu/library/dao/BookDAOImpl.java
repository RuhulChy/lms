package com.shu.library.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.shu.library.connection.ConnectionFactory;
import com.shu.library.dto.Book;

public class BookDAOImpl implements BookDAO{

	@Override
	public List<Book> findAll() throws SQLException {
		
		List<Book> bookList = new ArrayList<Book>();
		String query = "SELECT id, title, author, isbn, total_copies, available_copies FROM books ORDER BY title";
		
		try(Connection con = ConnectionFactory.requestConnection();
				PreparedStatement pstmt = con.prepareStatement(query);
				ResultSet res = pstmt.executeQuery()) {
			
			while(res.next()) {
				int id = res.getInt("id");
				String title = res.getString("title");
				String author = res.getString("author");
				String isbn = res.getString("isbn");
				int totalCopies = res.getInt("total_copies");
				int availableCopies = res.getInt("available_copies");
				
				Book b = new Book(id, title, author, isbn, totalCopies, availableCopies);
				bookList.add(b);
			}
			
		}
		return bookList;
	}

	@Override
	public Book findById(int id) throws SQLException {
		
		return null;
	}

	@Override
	public boolean add(Book b) throws SQLException {
		
		String query = "INSERT INTO books(title, author, isbn, total_copies, available_copies) VALUES("
				+ "?, ?, ?, ?, ?)";
		
		try(Connection con = ConnectionFactory.requestConnection();
				PreparedStatement pstmt = con.prepareStatement(query);) {
			pstmt.setString(1, b.getTitle());
			pstmt.setString(2, b.getAuthor());
			pstmt.setString(3, b.getIsbn());
			pstmt.setInt(4, b.getTotalCopies());
			pstmt.setInt(5, b.getTotalCopies());
			
			int rows = pstmt.executeUpdate();
			return rows>0;
		}
		
	}

	@Override
	public boolean update(Book b) throws SQLException {
		
		return false;
	}

	@Override
	public boolean delete(int id) throws SQLException {
		
		return false;
	}
	
}
