<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
	<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>User Registration Form</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@4.0.0/dist/css/bootstrap.min.css" integrity="sha384-Gn5384xqQ1aoWXA+058RXPxPg6fy4IWvTNh0E263XmFcJlSAwiGgFAW/dAiS6JXm" crossorigin="anonymous">
    <link href="https://fonts.googleapis.com/css2?family=Poppins:wght@400;500;600&display=swap" rel="stylesheet">
	<style>
	/* General Body & Background Styling */
body {
    margin: 0;
    font-family: 'Poppins', sans-serif;
   background-color: wheat;
    display: flex;
    justify-content: center;
    align-items: center;
    min-height: 100vh;
    padding: 20px;
}

/* Form Container */
.form-container {
    background-color: rgba(255, 255, 255, 0.95);
    padding: 30px 40px;
    border-radius: 12px;
    box-shadow: 0 8px 32px rgba(0, 0, 0, 0.2);
    width: 100%;
    max-width: 750px;
    backdrop-filter: blur(5px);
}

h1 {
    text-align: center;
    color: #333;
    margin-bottom: 25px;
    font-weight: 600;
}

/* Form Groups & Labels */
.form-group {
    margin-bottom: 20px;
}

label {
    display: block;
    margin-bottom: 8px;
    color: #555;
    font-weight: 500;
}

/* Input, Select Fields */
input[type ="text"],input[type="number"],input[type="date"],input[type= "file"],
select {
    width: 100%;
    padding: 12px 15px;
    border: 1px solid #ccc;
    border-radius: 8px;
    font-size: 16px;
    color: #333;
    box-sizing: border-box; /* Important for consistent sizing */
    transition: border-color 0.3s, box-shadow 0.3s;
}


input[type="text"]:focus,
select:focus {
    outline: none;
    border-color: #007bff;
    box-shadow: 0 0 0 3px rgba(0, 123, 255, 0.2);
}

small {
    display: block;
    margin-top: 5px;
    color: #777;
    font-size: 13px;
}

/* Specific styling for the course listbox */
.select-wrapper {
    position: relative;
}

select[size="4"] {
    padding-right: 40px; /* Make space for the icon */
}

/* Calendar icon from the image */
.select-wrapper::after {
    content: '📅';
    position: absolute;
    top: 50%;
    right: 15px;
    transform: translateY(-50%);
    pointer-events: none; /* Allows clicking through the icon */
    font-size: 16px;
    color: #888;
}

/* Radio Button Styling */
.radio-group {
    display: flex;
    align-items: center;
}

.radio-group input[type="radio"] {
    margin-right: 8px;
}

.radio-group label {
    margin: 0 20px 0 0; /* Reset default label margins */
    font-weight: 400;
    color: #333;
    cursor: pointer;
}


/* Submit Button */
button {
    width: 100%;
    padding: 12px;
    background-color: #007bff;
    border: none;
    border-radius: 8px;
    color: white;
    font-size: 16px;
    font-weight: 600;
    cursor: pointer;
    transition: background-color 0.3s, transform 0.2s;
}

button:hover {
    background-color: #0056b3;
    transform: translateY(-2px);
}
	</style>
</head>
<body>
    <div class="form-container">
       
        <form:form action="handle" method="post" modelAttribute="user" enctype="multipart/form-data">
            <h1>User Registration</h1>
            <c:if test="${error }">
            <div class="alert alert-danger" role="alert">
 		 	<p>Error : ${pageError }</p>
		</div> </c:if>
            <div class="form-group">
                <label for="name">Your name</label>
                <form:input path="name" id="name" placeholder="Enter Name" cssClass="form-control" />
            </div>

            <div class="form-group">
                <label for="dob">Your DOB</label>
                <form:input type="date" path="dob" id="dob" cssClass="form-control" />
            </div>

            <div class="form-group">
                <label for="address.street">Street</label>
                <form:input path="address.street" id="street" placeholder="Enter Street" cssClass="form-control" />
            </div>
            <div class="form-group">
                 <label for="address.city">City</label>
                 <form:input path="address.city" id="city" placeholder="Enter city" cssClass="form-control" />
            </div>

            
            <div class="form-group">
                <label for="file-upload">Upload Image</label>
                <form:input type="file" path="file" id="file-upload" />
            </div>
            
            <button type="submit">Submit</button>
        </form:form>
    </div>
</body>
</html>