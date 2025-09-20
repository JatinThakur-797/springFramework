<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
     <%@page isELIgnored = "false"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
    
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>User Registration</title>
<style>
/* Basic Reset and Font Styling */
body, html {
    margin: 0;
    padding: 0;
    height: 100%;
    font-family: Arial, sans-serif;
}
body{
 background-color: #121212; /* A darker, softer black */
    color: #e0e0e0;
}


/* Flexbox container to center the form */
.form_tag {
    background-color: #121212; /* A darker, softer black */
    color: #e0e0e0; /* A softer white for text */
    display: flex;
    justify-content: center;
    align-items: center;
}

/* The form container styling */
form {
    background-color: #1e1e1e;
    padding: 40px;
    border: 1px solid #333;
    border-radius: 10px; /* Rounded corners */
    box-shadow: 0 4px 15px rgba(0, 0, 0, 0.5); /* A subtle shadow to lift the form */
    width: 100%;
    max-width: 400px; /* Prevents the form from getting too wide on large screens */
    box-sizing: border-box; /* Ensures padding doesn't affect the final width */
}

/* Title inside the form */
h2 {
    text-align: center;
    margin-top: 0;
    margin-bottom: 30px;
    color: #ffffff;
}

/* A container for each form element (label + input) for proper spacing */
.form-group {
    margin-bottom: 20px;
}

/* Label styling */
label {
    display: block; /* Makes the label take up its own line */
    margin-bottom: 8px;
    font-weight: bold;
}

/* General Input field styling (text, password, email) */
input[type="text"],
input[type="password"],
input[type="email"] {
    width: 100%;
    padding: 12px;
    border: 1px solid #444;
    border-radius: 5px;
    background-color: #333;
    color: #e0e0e0;
    box-sizing: border-box; /* Critical for padding and width to work together */
    font-size: 16px;
}

input[type="text"]:focus,
input[type="password"]:focus,
input[type="email"]:focus {
    outline: none;
    border-color: #007bff; /* Highlight on focus */
    box-shadow: 0 0 5px rgba(0, 123, 255, 0.5);
}

/* Styling for the radio button area */
.radio-group {
    display: flex;
    align-items: center;
}

.radio-group label {
    margin-bottom: 0; /* Override default label margin */
    margin-right: 15px;
    font-weight: normal;
}

.radio-group input[type="radio"] {
    margin-right: 5px;
}

/* Submit button styling */
input[type="submit"] {
    width: 100%;
    padding: 12px;
    border: none;
    border-radius: 5px;
    background-color: #007bff;
    color: white;
    font-size: 16px;
    font-weight: bold;
    cursor: pointer; /* Changes cursor to a pointer on hover */
    transition: background-color 0.3s ease; /* Smooth transition for hover effect */
}

/* Submit button hover effect */
input[type="submit"]:hover {
    background-color: #0056b3;
}
.header{
display: flex;
flex-direction: column;
justify-content: center;
align-items: center;
}

</style>
</head>
<body>

	<div class= "header">
    <h1>${head }</h1>
	<h3>${desc }</h3></div>
	<div class = "form_tag">
    <form action="processform" method="post">
        <h2>Create Account</h2>

        <div class="form-group">
            <label for="username">Username:</label>
            <input type="text" id="username" name="username" placeholder="Enter your username">
        </div>
        
        <div class="form-group">
            <label for="email">Email:</label>
            <input type="email" id="email" name="email" placeholder="Enter your email" required>
        </div>

        <div class="form-group">
            <label for="password">Password:</label>
            <input type="password" id="password" name="password" placeholder="Enter your password" required>
        </div>

        <div class="form-group">
            <label>Gender:</label>
            <div class="radio-group">
                <input type="radio" id="male" name="gender" value="male">
                <label for="male">Male</label>
                
                <input type="radio" id="female" name="gender" value="female">
                <label for="female">Female</label>
            </div>
        </div>

        <input type="submit" value="Submit">
    </form>
</div>
</body>
</html>