package com.shu.library.dao;

import java.sql.SQLException;
import java.util.List;

import com.shu.library.dto.Issue;

public interface IssueDAO {
	boolean issueBook(int bookId, int memberId, int userId) throws SQLException;
	List<Issue> findOutstanding() throws SQLException;
	boolean returnBook(int issueId) throws SQLException;
}
