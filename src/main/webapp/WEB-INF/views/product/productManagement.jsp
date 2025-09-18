<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<%@ taglib uri="http://www.springframework.org/tags/form" prefix="f" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>products management</title>
</head>
<body>
	<h3>product list</h3>
	<hr>
	<table border="1">
		<tr>
			<th>Avatar</th>
			<th>Product name</th>
			<th>Price</th>
			<th>Description</th>
		</tr>
		<c:forEach items="${products}" var="product">
			<tr>
				<td>
				<a href="/BasicShop/product-detail/${product.getId()}">
				<img style="width: 50px;" alt="" src="${pageContext.request.contextPath}/photos/product/${product.getAvatar()}">
				</a>
					
				</td>
				<td><a href="/BasicShop/product-detail/${product.getId()}">${product.getName()}</a></td>
				<td>${product.getPrice()}</td>
				<td>${product.getDescription()}</td>
			</tr>
		</c:forEach>
		
		<p>Search product here</p>
	
		<form action="${pageContext.request.contextPath}/search-products" method="GET" >
			<input name="value"/>
			<button type="submit">SEARCH</button>
		</form>
		

	</table>
</body>
</html>
