package com.shu.library.dto;

import java.time.LocalDate;

public class Issue {
	private int id;
	private int userId;
	private int bookId;
	private int memberId;
	private LocalDate issueDate;
	private LocalDate returnDate;
	private String bookTitle;
	private String memberName;
	
	public Issue() {}
	
	public Issue(int id, int userId, int bookId, int memberId, LocalDate issueDate, LocalDate returnDate,
			String bookTitle, String memberName) {
		
		this.id = id;
		this.userId = userId;
		this.bookId = bookId;
		this.memberId = memberId;
		this.issueDate = issueDate;
		this.returnDate = returnDate;
		this.bookTitle = bookTitle;
		this.memberName = memberName;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public int getUserId() {
		return userId;
	}

	public void setUserId(int userId) {
		this.userId = userId;
	}

	public int getBookId() {
		return bookId;
	}

	public void setBookId(int bookId) {
		this.bookId = bookId;
	}

	public int getMemberId() {
		return memberId;
	}

	public void setMemberId(int memberId) {
		this.memberId = memberId;
	}

	public LocalDate getIssueDate() {
		return issueDate;
	}

	public void setIssueDate(LocalDate issueDate) {
		this.issueDate = issueDate;
	}

	public LocalDate getReturnDate() {
		return returnDate;
	}

	public void setReturnDate(LocalDate returnDate) {
		this.returnDate = returnDate;
	}

	public String getBookTitle() {
		return bookTitle;
	}

	public void setBookTitle(String bookTitle) {
		this.bookTitle = bookTitle;
	}

	public String getMemberName() {
		return memberName;
	}

	public void setMemberName(String memberName) {
		this.memberName = memberName;
	}
	
	@Override
	public String toString() {
		return "Issue id: "+id+" issue date: "+issueDate+" return date: "+returnDate;
	}
	
}
