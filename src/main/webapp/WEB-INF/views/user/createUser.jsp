<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="f"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Sign up</title>
</head>
<body>
	<h3>SIGN UP</h3>
	<f:form modelAttribute="user" enctype="multipart/form-data"
		action="/BasicShop/user-sign-up" method="post">
		<label>user name:</label>
		<f:input path="name" />
		<p style="color: red;">
			<f:errors path="name"></f:errors>
		</p>
		<br/>
		<label>password:</label>
		<f:input path="password" />
		<p style="color: red;">
			<f:errors path="password"></f:errors>
		</p>
		<br/>
		<label>email:</label>
		<f:input path="email" />
		<p style="color: red;">
			<f:errors path="email"></f:errors>
		</p>
		<br/>
		<f:input path="uploadAvt" type="file"/>
		<br/>
		<br/>
		<button type="submit">SIGN UP</button>
	</f:form>
</body>
</html>