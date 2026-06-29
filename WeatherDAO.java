package com.wipro.weather.dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.text.DateFormat;
import java.text.SimpleDateFormat;

import com.wipro.weather.bean.WeatherBean;
import com.wipro.weather.util.DBUtil;

public class WeatherDAO {
	private Connection con=null;
public String createForecast(WeatherBean weatherBean) {
	try {
	con=DBUtil.getDBConnection();
	String q="insert into weather_tbl values(?,?,?,?,?,?,?)";
	PreparedStatement ps=con.prepareStatement(q);
	Date date = new Date( weatherBean.getDate().getTime());
	ps.setString(1, weatherBean.getReportId());
	ps.setString(2, weatherBean.getLocation());
	ps.setDate(3, date);
	ps.setInt(4, weatherBean.getTemperature());
	ps.setInt(5, weatherBean.getHumidity());
	ps.setString(6, weatherBean.getWind());
	ps.setString(7, weatherBean.getForecast());
	if(ps.executeUpdate()==1) {
		return weatherBean.getReportId();
	}
	}
	catch(Exception e) {
		System.out.println(e);
	}
	return "FAIL";
}
public WeatherBean fetchForecast(String location,Date date) {
	WeatherBean wb=null;
	try {
		con=DBUtil.getDBConnection();
		String q="select * from weather_tbl where location=?and r_date=?";
		PreparedStatement ps=con.prepareStatement(q);	
		ps.setString(1, location);
		ps.setDate(2, date);
		ResultSet rs= ps.executeQuery();
		while(rs.next()) {
			wb=new WeatherBean();
			wb.setReportId(rs.getString(1));
			wb.setLocation(location);
			wb.setDate(date);
			wb.setTemperature(rs.getInt(4));
			wb.setHumidity(rs.getInt(5));
			wb.setWind(rs.getString(6));
			wb.setForecast(rs.getString(7));
		}
	}
	catch(Exception e)
	{
		System.out.println(e);
	}
	return wb;
}
public String generateReportId(String location,Date date) {
	String s="";
	try {
		con=DBUtil.getDBConnection();
		String q="select weather_seq.nextval from dual";
		PreparedStatement ps=con.prepareStatement(q);
		ResultSet rs=ps.executeQuery();
		DateFormat
		format=new SimpleDateFormat("yyyyMMdd");
		String temp=format.format(date);
		s=s+temp+location.substring(0,2).toUpperCase();
		while(rs.next())
		{
			 int t =rs.getInt(1);
			 s=s+t;
		}
	}
	catch(Exception e) {
		System.out.println(e);
	}
	return s;
	
}
public boolean reportExists(String location,Date date) {
	WeatherBean wb= fetchForecast(location,date);
	if(wb!=null)
	{
		return true;
	}
	else {
		return false;
	}
}
}
