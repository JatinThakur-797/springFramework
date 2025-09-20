<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@page isELIgnored = "false"%>
    <%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Centered Search Box</title>
    <link rel="stylesheet" href="<c:url value = "/resources/css/style.css" />">
      <script src="<c:url value = "/resources/js/script.js"/>"></script>
   
   <style>
        /* Basic reset and background */
        body, html {
            height: 100%;
            margin: 0;
            font-family: Arial, Helvetica, sans-serif;
            background: #f2f2f2; /* Light grey background */
        	background-color: aqua;
        }

        /* Flexbox container to center the search box */
        .search-container {
               height: 46vh;
               width : 100vw;
   	      display: flex;
            justify-content: center; /* Horizontally center */
            align-items: center;    /* Vertically center */
        }
        .search-div{
        height: 46vh;
        width: 50%;
        background-color: Wheat; 
        border : 2px solid black;
         display: flex;
            justify-content: center; /* Horizontally center */
            align-items: center;  
            flex-direction: column;
          }	
        

        /* The form wrapper */
        .search-bar {
            display: flex;
            align-items: center;
            background-color: #fff;
            border-radius: 50px; /* Fully rounded corners */
            padding: 10px 20px;
            box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);
            width: 100%;
            max-width: 500px; /* Set a max-width for larger screens */
        }

        /* The search input field */
        .search-bar input {
            flex-grow: 1; /* Allows the input to take up available space */
            border: none;
            outline: none;
            font-size: 16px;
            padding: 10px;
            background: transparent;
        }
        
        /* The search button */
        .search-bar button {
            border: none;
            background: #007bff; /* A nice blue color */
            color: white;
            width: 40px;
            height: 40px;
            border-radius: 50%; /* Makes the button a perfect circle */
            cursor: pointer;
            display: flex;
            justify-content: center;
            align-items: center;
            transition: background-color 0.3s ease; /* Smooth hover effect */
        }

        .search-bar button:hover {
            background: #0056b3; /* Darker blue on hover */
        }

        /* SVG icon style */
        .search-bar button svg {
            width: 20px;
            height: 20px;
        }
		.logo{
		display : flex;
		justify-content: center;
		align-items: center;
		}
		.logo>img{
		height : 40px;
	
		border: 2px solid red;
		border-radius: 50%;
		
		}
    </style>
</head>
<body>
    <div class="search-container">
	<div class = "search-div">
	<div class = "logo">
		<img alt="img" src="<c:url value = "/resources/images/Untitled.png"/>">
    <h1>My Search </h1>
	</div>
        <form action="search" method="post" class="search-bar">
            <input type="text" name="q" placeholder="Search anything...">
            <button type="submit">
                <svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 512 512" fill="currentColor">
                    <path d="M416 208c0 45.9-14.9 88.3-40 122.7L502.6 457.4c12.5 12.5 12.5 32.8 0 45.3s-32.8 12.5-45.3 0L330.7 376c-34.4 25.2-76.8 40-122.7 40C93.1 416 0 322.9 0 208S93.1 0 208 0S416 93.1 416 208zM208 352a144 144 0 1 0 0-288 144 144 0 1 0 0 288z"/>
                </svg>
            </button>
        </form>
        <h1>Welcome to Search anything</h1>
    </div>
</div>
</body>
</html>