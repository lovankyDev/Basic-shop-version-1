<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>


<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>user detail: ${user.getName()}</title>
</head>
<body>
	<h3>USER DETAIL</h3>
	<hr />

	<img style="width: 150px;" alt="avatar"
		src="${pageContext.request.contextPath}/photos/${user.getAvatar()}">
	<h4>User name: ${user.getName()}.</h4>
	<h4>Email: ${user.getEmail()} </h4>

</body>
</html>