<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="com.wipro.weather.bean.WeatherBean" %>

<html>
<head>
<title>Display Forecast</title>
</head>
<body>

<%
String msg = request.getParameter("msg");

if(msg != null){
%>
    <%= msg %>
<%
}
else{
    WeatherBean wb = (WeatherBean)request.getAttribute("wb");

    if(wb != null){
%>

<table border="1">
    <tr>
        <th>Report ID</th>
        <th>Location</th>
        <th>Date</th>
        <th>Temperature</th>
        <th>Humidity</th>
        <th>Wind</th>
        <th>Forecast</th>
    </tr>

    <tr>
        <td><%= wb.getReportId() %></td>
        <td><%= wb.getLocation() %></td>
        <td><%= wb.getDate() %></td>
        <td><%= wb.getTemperature() %></td>
        <td><%= wb.getHumidity() %></td>
        <td><%= wb.getWind() %></td>
        <td><%= wb.getForecast() %></td>
    </tr>
</table>

<%
    }
    else{
%>
    No matching records exists! Please try again!
<%
    }
}
%>

</body>
</html>