<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@page isELIgnored = "false"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
    
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Registration Success</title>
</head>
<body>

<center>
	
	<hr>
	<h1>Registration success</h1>
	<h2>Username : ${user.getName() }</h2>
	<h2>ID : ${user.getId() }</h2>
	<h2>Date of Birth : ${user.getDob() }</h2>
	<h2>Course : ${user.getCourse() }</h2>
	<h2>Gender : ${user.getGender() }</h2>
	<h2>Student Type : ${user.getType() }</h2>
	<h2>Address : ${user.getAddress() }</h2>
	 <c:if test="${not empty uploadedImageName}">
        <hr>
        <h3>Your Uploaded Image:</h3>
        <img  src="<c:url value='/resources/images/${uploadedImageName}' />" height="100px"  alt="Uploaded Profile Image">
        
    </c:if>
</body>
</html>