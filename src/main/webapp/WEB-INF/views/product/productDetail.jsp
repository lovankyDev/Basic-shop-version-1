<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Product detail: ${product.getName()}</title>
</head>
<body>
	<h3>Product detail: ${product.getName()}</h3>
	<hr>
	<p>Name: ${product.getName()}</p>
	<p>Name: ${product.getPrice()}</p>
	<p>Name: ${product.getDescription()}</p>
	<hr>
	<c:forEach items="${product.getPhotos()}" var="photo">
		<img style="width: 50px;" alt=""
			src="${pageContext.request.contextPath}/photos/product/${photo}">
	</c:forEach>
	<hr>
	<div>
		<a href="/BasicShop/product-photo-add/${product.getId()}/${product.getName()}">Edit product photos</a> 
		<a href="/BasicShop/product-update/${product.getId()}">Update</a>
		 <a href="/BasicShop/product-delete/${product.getId()}">Delete</a>
	</div>


</body>
</html>