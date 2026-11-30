<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<title>Book List</title>
<link rel="stylesheet"
      href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
	
	<p>
		<c:out value="${error}" />
	</p>
	
	<a href="${pageContext.request.contextPath}/books/new">Click to add new books</a><br>
	
	<a href="${pageContext.request.contextPath}/issue">Click to issue a book</a><br>
	
	<a href="${pageContext.request.contextPath}/return">Click to return books currently out</a><br>
	
	<a href="${pageContext.request.contextPath}/logout">Logout</a>
	
	<h2>List of all the books:</h2>
	<section>
		<table border="1">
		<thead>
			<tr>
				<th>ID</th>
				<th>Title</th>
				<th>Author</th>
				<th>ISBN</th>
				<th>Total copies</th>
				<th>Available copies</th>
				<th></th>
				<th></th>
			</tr>
		</thead>
		<tbody>
			<c:forEach var="b" items="${books}">
				<tr>
					<td>${b.id}</td>
					<td><c:out value="${b.title}" /></td>
					<td><c:out value="${b.author}" /></td>
					<td><c:out value="${b.isbn}" /></td>
					<td>${b.totalCopies}</td>
					<td>${b.availableCopies}</td>
					<td><a href="${pageContext.request.contextPath}/books/edit?id=${b.id}">Edit</a></td>
					<td>
						<form action="${pageContext.request.contextPath}/books/delete" method="post"
						onsubmit="return confirm('Delete this book?')">
							<input type="hidden" name="id" value="${b.id}">
							<button type="submit">Delete</button>
						</form>
					</td>
				</tr>
			</c:forEach>
		</tbody>
	</table>
	</section>
</body>
</html>