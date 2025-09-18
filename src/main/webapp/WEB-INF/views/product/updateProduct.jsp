<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="f"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Edit product's information</title>
</head>
<body>
	<h3>Edit product's information</h3>
	<hr>
	<f:form modelAttribute="product"
		action="/BasicShop/product-update" method="POST">
		<f:hidden path="id"/>
		<label>Name:</label>
		<f:input path="name" />
		<label>Price:</label>
		<f:input path="price" />
		<br>
		<label>Description:</label>
		<f:textarea path="description" />
		<br>
		<button type="submit">SAVE</button>
	</f:form>
</body>
</html>