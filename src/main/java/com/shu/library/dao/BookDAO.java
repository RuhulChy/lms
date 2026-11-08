package com.shu.library.dao;

import java.sql.SQLException;
import java.util.List;

import com.shu.library.dto.Book;

public interface BookDAO {
	List<Book> findAll() throws SQLException;
	Book findById(int id) throws SQLException;
	boolean add(Book b) throws SQLException;
	boolean update(Book b) throws SQLException;
	boolean delete(int id) throws SQLException;
	List<Book> findAvailable() throws SQLException;
}
