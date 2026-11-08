package com.shu.library.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import com.shu.library.connection.ConnectionFactory;
import com.shu.library.dto.Book;
import com.shu.library.dto.Issue;

public class IssueDAOImpl implements IssueDAO {

	@Override
	public boolean issueBook(int bookId, int memberId, int userId) throws SQLException {

		String query = "INSERT INTO issues(book_id, member_id, user_id) VALUES(?, ?, ?)";
		String query2 = "UPDATE books SET available_copies = available_copies-1 WHERE id = ? AND available_copies>0";

		try (Connection con = ConnectionFactory.requestConnection()) {

			con.setAutoCommit(false);

			try {

				try (PreparedStatement pstmt = con.prepareStatement(query2)) {

					pstmt.setInt(1, bookId);

					int rows = pstmt.executeUpdate();
					if (rows == 0) {
						con.rollback();
						return false;
					}

				}

				try (PreparedStatement pstmt = con.prepareStatement(query)) {

					pstmt.setInt(1, bookId);
					pstmt.setInt(2, memberId);
					pstmt.setInt(3, userId);

					pstmt.executeUpdate();
				}

				con.commit();
				return true;
			} catch (SQLException e) {
				con.rollback();
				throw e;
			}

		}

	}

	@Override
	public List<Issue> findOutstanding() throws SQLException {

		List<Issue> issueList = new ArrayList<Issue>();
		String query = "SELECT i.id, i.user_id, i.book_id, i.member_id, i.issue_date, i.return_date, b.title, m.name "
				+ "FROM issues i " + "JOIN books b ON i.book_id=b.id " + "JOIN members m ON i.member_id=m.id "
				+ "WHERE i.return_date IS NULL " + "ORDER BY i.issue_date";

		try (Connection con = ConnectionFactory.requestConnection();
				PreparedStatement pstmt = con.prepareStatement(query);
				ResultSet res = pstmt.executeQuery()) {

			while (res.next()) {
				int id = res.getInt("id");
				int userId = res.getInt("user_id");
				int bookId = res.getInt("book_id");
				int memberId = res.getInt("member_id");
				LocalDate issueDate = res.getObject("issue_date", LocalDate.class);
				LocalDate returnDate = res.getObject("return_date", LocalDate.class);
				String bookTitle = res.getString("title");
				String memberName = res.getString("name");

				Issue i = new Issue(id, userId, bookId, memberId, issueDate, returnDate, bookTitle, memberName);
				issueList.add(i);
			}

		}
		return issueList;
	}

	@Override
	public boolean returnBook(int issueId) throws SQLException {

		String query = "UPDATE issues SET return_date = CURRENT_DATE WHERE id = ? AND return_date IS NULL";
		String query2 = "UPDATE books SET available_copies = available_copies+1 "
				+ "WHERE id = (SELECT book_id FROM issues WHERE id = ?)";

		try (Connection con = ConnectionFactory.requestConnection()) {

			con.setAutoCommit(false);

			try {

				try (PreparedStatement pstmt = con.prepareStatement(query)) {

					pstmt.setInt(1, issueId);

					int rows = pstmt.executeUpdate();
					if (rows == 0) {
						con.rollback();
						return false;
					}

				}

				try (PreparedStatement pstmt = con.prepareStatement(query2)) {

					pstmt.setInt(1, issueId);

					pstmt.executeUpdate();
				}

				con.commit();
				return true;
			} catch (SQLException e) {
				con.rollback();
				throw e;
			}

		}

	}

}
