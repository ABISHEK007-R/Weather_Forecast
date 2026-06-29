package com.wipro.weather.service;

import java.sql.Date;

import com.wipro.weather.bean.WeatherBean;
import com.wipro.weather.dao.WeatherDAO;
import com.wipro.weather.util.InvalidInputException;

public class Administrator {
	WeatherDAO wdao=null;
	public String addForecast(WeatherBean weatherBean) throws InvalidInputException{
		String st2="ALREADY EXISTS";
		if(weatherBean!=null&&weatherBean.getLocation()!=null&&weatherBean.getDate()!=null
				&&weatherBean.getLocation().length()>=2
				) {
			wdao=new WeatherDAO();
			Date date=new Date(weatherBean.getDate().getTime());
			if(wdao.reportExists(weatherBean.getLocation(),date)) {
				return st2;
			}
			else {
				wdao=new WeatherDAO();
				String st=wdao.generateReportId(weatherBean.getLocation(),date);
				weatherBean.setReportId(st);
				st2=wdao.createForecast(weatherBean);
			}
		}
		else {
			throw new InvalidInputException();
		}
		return st2;
	}
	public WeatherBean viewForecast(String location,Date date) {
		wdao=new WeatherDAO();
		WeatherBean wb=wdao.fetchForecast(location, date);
		return wb;
	}
}
