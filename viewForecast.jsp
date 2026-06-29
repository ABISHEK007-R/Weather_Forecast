<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<form action="MainServlet" method="post">
<input type="hidden"
name="operation"
value="viewForecast">
Date    :<input type="date" name="date">
Location:<input type="text" name="location">
<button type="submit">View Forecast</button>
</form>
</body>
</html>