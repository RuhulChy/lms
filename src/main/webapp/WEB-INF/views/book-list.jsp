<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<title>Book List</title>
</head>
<body>
	
	<a href="${pageContext.request.contextPath}/books/new">Click to add new books</a>
	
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
				</tr>
			</c:forEach>
		</tbody>
	</table>
	</section>
</body>
</html>