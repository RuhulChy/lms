<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<title>Issue a book</title>
<link rel="stylesheet"
      href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>

	<h2>Issue a book</h2>

	<p>
		<c:out value="${error}" />
	</p>

	<c:choose>
		<c:when test="${empty books}">
			<p>No books are available to issue.</p>
		</c:when>
		<c:otherwise>
			<form action="${pageContext.request.contextPath}/issue" method="post">
				<fieldset>
					<legend>Issue</legend>

					<label for="bookId">Book:</label>
					<select name="bookId" id="bookId" required>
						<c:forEach var="b" items="${books}">
							<option value="${b.id}">
								<c:out value="${b.title}" />
								(${b.availableCopies} available)
							</option>
						</c:forEach>
					</select><br>

					<label for="memberId">Member:</label>
					<select name="memberId" id="memberId" required>
						<c:forEach var="m" items="${members}">
							<option value="${m.id}">
								<c:out value="${m.name}" />
							</option>
						</c:forEach>
					</select><br>

					<button type="submit">Issue</button>
				</fieldset>
			</form>
		</c:otherwise>
	</c:choose>

	<a href="${pageContext.request.contextPath}/return">Books currently out</a>
	<a href="${pageContext.request.contextPath}/books">Book List</a>
</body>
</html>
