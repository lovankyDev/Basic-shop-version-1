<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="f"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>${name}'s photos</title>
</head>
<body>
	<h3>name: ${name}</h3>
	<hr>
	<c:forEach items="${photos}" var="photo">
		<img style="width: 100px;" alt="photo" src="${pageContext.request.contextPath}/photos/product/${photo}">
		<a href="/BasicShop/product-photo-delete?productId=${request.getId()}&photoName=${photo}">Delete</a>
	</c:forEach>
	<hr>
	<f:form modelAttribute="request" enctype="multipart/form-data"
		action="/BasicShop/product-photo-add" method="POST">
		<f:hidden path="id"/>
		<f:input path="photos" type="file" multiple="multiple"/>
		<br>
		<button type="submit">ADD</button>
	</f:form>
</body>
</html>