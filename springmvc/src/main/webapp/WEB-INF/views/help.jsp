<%@page import="java.time.LocalDateTime"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@page isELIgnored = "false"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Help us</title>
</head>
<body>
<h1>This is help page</h1>
<h1>I am ${name }</h1>
	
	 <h2>Date = ${date } </h2>
	 <h2> Friends = 
	 <c:forEach var = "item" items = "${f }">
	 <h1>${item }</h1>
	 </c:forEach>
	 
	</h2>
</body>
</html>