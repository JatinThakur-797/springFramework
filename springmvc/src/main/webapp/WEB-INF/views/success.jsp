<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@page isELIgnored = "false"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
    
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

<center>
	<h1>${head }</h1>
	<h3>${desc }</h3></center>
	<hr>
	<h1>Registration success</h1>
	<h2>Username : ${user.getUsername() }</h2>
	<h2>Email : ${user.getEmail() }</h2>
	<h2>Password : ${user.getPassword() }</h2>
	<h2>Gender : ${user.getGender() }</h2>
</body>
</html>