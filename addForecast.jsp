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
<input type="hidden" name="operation" value="newForecast">
Date       :<input type="date" name="date"><br>
Forecast   :<input type="text" name="forecast"><br>
Location   :<input type="text" name="location"><br>
Humidity   :<input type="text" name="humidity"><br>
Temperature:<input type="text" name="temperature"><br>
Wind       :<input type="text" name="wind"><br>
<button type="submit" value="Add Forecast">Add Forecast</button>
</form>
</body>
</html>