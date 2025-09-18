<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>HOME FOR ADMIN</title>
</head>
<body>
	<h4>User name: ${user.getName()}(admin)</h4>
	<hr>
	<a href="/BasicShop/users">users management</a>
	<a href="/BasicShop/products">products management</a>
	<a href="/Basic/orders">orders management</a>
	<a href="/Basic/log-out">logout</a>
	
</body>
</html>