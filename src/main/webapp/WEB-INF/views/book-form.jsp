<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<title>Book form</title>
<link rel="stylesheet"
      href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>

	<p>
		<c:out value="${error}" />
	</p>

	<c:choose>
		<c:when test="${book != null}">
			<c:set var="formAction" value="/books/update" />
			<c:set var="formHeading" value="Edit a book" />
			<c:set var="buttonText" value="Update" />
		</c:when>
		<c:otherwise>
			<c:set var="formAction" value="/books/add" />
			<c:set var="formHeading" value="Add a book" />
			<c:set var="buttonText" value="Add" />
		</c:otherwise>
	</c:choose>

	<form action="${pageContext.request.contextPath}${formAction}"
		method="post">
		<fieldset>
			<legend>
				<c:out value="${formHeading}" />
			</legend>

			<c:if test="${book != null}">
				<input type="hidden" name="id" value="<c:out value='${book.id}' />">
			</c:if>

			<label for="title">Title:</label> 
			<input type="text" name="title" id="title" maxlength="99" required value="<c:out value='${book.title}' />"><br> 
			<label for="author">Author:</label> 
			<input type="text" name="author" id="author" maxlength="99" required value="<c:out value='${book.author}' />"><br> 
			<label for="isbn">ISBN:</label> 
			<input type="text" name="isbn" id="isbn" maxlength="17" required value="<c:out value='${book.isbn}' />"><br> 
			<label for="totalcopies">Total copies:</label> 
			<input type="number" name="totalCopies" id="totalcopies" min="1" required value="<c:out value='${book.totalCopies}' />"><br>
			<button type="submit"><c:out value="${buttonText}" /></button>
		</fieldset>
	</form>
	<a href="${pageContext.request.contextPath}/books">Book List</a>
</body>
</html>