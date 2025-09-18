<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
 <%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>user list</title>
</head>
<body>
	<h2>User list</h2>
	<hr/>
	<table border="1">
		<tr>
			<th>ORDER</th>
			<th>USER NAME</th>
			<th>GMAIL</th>
			<th>OPTION</th>
		</tr>
		
		<c:forEach items="${users}" var="user" varStatus="status">
			<tr>
				<td>${status.count}</td>
				<td><a href="${pageContext.request.contextPath}/user-detail/${user.getId()}">${user.getName()}</a></td>
				<td>${user.getEmail()}</td>
				<td><a href="${pageContext.request.contextPath}/user-delete/${user.getId()}">DELETE</a></td>
				<td><a href="${pageContext.request.contextPath}/user-update/${user.getId()}">UPDATE</a></td>
				
			</tr>
			
		</c:forEach>
	</table>
	<a href="">HOME</a>

</body>
</html>