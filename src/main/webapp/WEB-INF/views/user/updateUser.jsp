<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="f" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>update user: ${user.getName()}</title>
</head>
<body>
	<h3>Update user:  ${user.getName()}</h3>
	<f:form modelAttribute="user" enctype="multipart/form-data"
	action="/BasicShop/user-update" method="POST"
	>	
	<f:hidden path="id"/>
	<label>Password: </label><f:input path="password"/>
	<label>Email: </label><f:input path="email"/>
	<f:hidden path="avatar"/>
	<f:input path="uploadAvt" type="file"/>
	<button type="submit">SAVE</button>
	</f:form>
</body>
</html>