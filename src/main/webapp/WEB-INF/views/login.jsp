<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<title>Login</title>
<link rel="stylesheet"
      href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>

	<p>
		<c:out value="${error}" />
	</p>

	<form action="${pageContext.request.contextPath}/login" method="post">
		<fieldset>
			<legend>Login</legend>
			<label for="username">Username:</label>
			<input type="text" name="name" id="username"><br>
			<label for="pw">Password:</label>
			<input type="password" name="password" id="pw"><br>
			<button type="submit">Login</button>
		</fieldset>
	</form>
</body>
</html>