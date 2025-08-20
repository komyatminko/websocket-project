package com.startinpoint.proj.websocket.utils;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class DateUtils {

	public boolean isExceedToday(Date chooseDate, Date currentDate) {
		return chooseDate.after(currentDate);
	}

//	public String calServingDaysDuration(LocalDate joinDate, LocalDate currentDate) {
//		Period period = Period.between(joinDate, currentDate);
//		int years = period.getYears();
//		int months = period.getMonths();
//		int days = period.getDays();
//
//		return years + " years, " + months + " months, " + days + " days";
//	}

	public Date stringToDate(String date) {
		SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
		Date result = null;
		try {
			result = formatter.parse(date);
		} catch (ParseException e) {
			e.printStackTrace();
		}
		// System.out.println("Converted date format: " + result);
		return result;
	}

	public String calServingDaysDuration(Date joinDate, Date currentDate) {

		long diffInMillis = currentDate.getTime() - joinDate.getTime();

		long totalDays = diffInMillis / (1000 * 60 * 60 * 24);

		long years = totalDays / 365;
		long remainingDays = totalDays % 365;

		long months = remainingDays / 30;
		long days = remainingDays % 30;

		return years + " years, " + months + " months, " + days + " days";
	}

	public int calServingDuration(Date joinDate, Date currentDate) {
		return calDuration(joinDate, currentDate);
	}

	public int calAge(Date birthday, Date currentDate) {
		int age = calDuration(birthday, currentDate);
		System.out.println("birthday date: " + birthday + ", age: " + age);
		return age;
	}

	private int calDuration(Date specificDate, Date currentDate) {
		System.out.println(
				"Calculating time duration ... (specific date) " + specificDate + " (current date) " + currentDate);
		long specificDateInMillis = specificDate.getTime();
		long currentInMillis = currentDate.getTime();

		long diff = currentInMillis - specificDateInMillis;

		long millisPerYear = 1000L * 60 * 60 * 24 * 365;
		int duration = (int) (diff / millisPerYear);

		return duration;
	}

}
