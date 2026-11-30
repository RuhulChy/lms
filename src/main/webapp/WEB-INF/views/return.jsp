<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<title>Books currently out</title>
<link rel="stylesheet"
      href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>

	<h2>Books currently out</h2>

	<c:choose>
		<c:when test="${empty issues}">
			<p>No books are currently out.</p>
		</c:when>
		<c:otherwise>
			<table border="1">
				<thead>
					<tr>
						<th>Issue ID</th>
						<th>Book</th>
						<th>Member</th>
						<th>Issued on</th>
						<th></th>
					</tr>
				</thead>
				<tbody>
					<c:forEach var="i" items="${issues}">
						<tr>
							<td>${i.id}</td>
							<td><c:out value="${i.bookTitle}" /></td>
							<td><c:out value="${i.memberName}" /></td>
							<td>${i.issueDate}</td>
							<td>
								<form action="${pageContext.request.contextPath}/return" method="post"
									onsubmit="return confirm('Mark this book as returned?')">
									<input type="hidden" name="issueId" value="${i.id}">
									<button type="submit">Return</button>
								</form>
							</td>
						</tr>
					</c:forEach>
				</tbody>
			</table>
		</c:otherwise>
	</c:choose>

	<a href="${pageContext.request.contextPath}/issue">Issue a book</a>
	<a href="${pageContext.request.contextPath}/books">Book List</a>
</body>
</html>
