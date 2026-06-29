package com.wipro.weather.servlets;
import java.io.IOException;
import java.util.Date;

import com.wipro.weather.bean.WeatherBean;
import com.wipro.weather.service.Administrator;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/MainServlet")
public class MainServlet extends HttpServlet {
	private WeatherBean wb;
	private Administrator admin;
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String operation=request.getParameter("operation");
		if(operation.equals("newForecast")) {
		String s=addForecast(request);
		if(s.equals("FAIL"))
		response.sendRedirect("error.html");
		else {
			response.sendRedirect("success.html");
		}
		}
		if(operation.equals("viewForecast")) {
		wb=viewForecast(request);
		if(wb==null) {
			response.sendRedirect("displayForecast.jsp?msg=NO matching records exists!Please try again");
		}
		else {
			request.setAttribute("wb", wb);
			RequestDispatcher rd=request.getRequestDispatcher("displayForecast.jsp");
			rd.forward(request, response);
		
		}
		}
	}
	public String addForecast(HttpServletRequest request) {
	    wb=new WeatherBean();
	    String res="";
	    java.sql.Date sqlDate = java.sql.Date.valueOf(request.getParameter("date"));
	    wb.setDate(new java.util.Date(sqlDate.getTime()));
	    wb.setForecast(request.getParameter("forecast"));
	    wb.setHumidity(Integer.parseInt(request.getParameter("humidity")));
	    wb.setLocation(request.getParameter("location"));
	    wb.setTemperature(Integer.parseInt(request.getParameter("temperature")));
	    wb.setWind(request.getParameter("wind"));
	    admin =new Administrator();
	    try {
	    res=admin.addForecast(wb);
	    }
	    catch(Exception e) {
	    	System.out.println(e);
	    }
		return res;
	}
	public WeatherBean viewForecast(HttpServletRequest request) {
		 wb=new WeatherBean();
		 java.sql.Date date = java.sql.Date.valueOf(request.getParameter("date"));
		 admin= new Administrator();
		 wb=admin.viewForecast(request.getParameter("location"),date);
		 return wb;
	}
}
