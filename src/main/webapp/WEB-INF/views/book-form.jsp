<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<title>Book form</title>
</head>
<body>

	<p>${error}</p>

	<form action="${pageContext.request.contextPath}/books/add" method="post">
		<fieldset>
			<legend>Add a book</legend>
			<label for="title">Title:</label>
			<input type="text" name="title" id="title" maxlength="99" required><br>
			<label for="author">Author:</label>
			<input type="text" name="author" id="author" maxlength="99" required><br>
			<label for="isbn">ISBN:</label>
			<input type="text" name="isbn" id="isbn" maxlength="17" required><br>
			<label for="totalcopies">Total copies:</label>
			<input type="number" name="totalCopies" id="totalcopies" min="1" required><br>
			<button type="submit">Add</button>
		</fieldset>
	</form>
	<a href="${pageContext.request.contextPath}/books">Book List</a>
</body>
</html>