<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="f"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>upload a new product</title>
</head>
<body>
	<h3>Upload product</h3>
	<hr>
	<f:form modelAttribute="product" enctype="multipart/form-data"
		action="/BasicShop/upload-product" method="POST">
		<label>Name:</label>
		<f:input path="name" />
		<label>Price:</label>
		<f:input path="price" />
		<br>
		<label>Description:</label>
		<f:textarea path="description" />
		<label>Product photos:</label>
		<f:input path="uploadPhotos" type="file" multiple="multiple"/>
		<br>
		<button type="submit">POST</button>
	</f:form>
</body>
</html>