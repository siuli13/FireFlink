package com.flipkart.Generic.JavaUtility;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Random;

public class JavaUtility {

	public int generateRandomNumber() {
		return new Random().nextInt(3000);
	}

	public String generateRequiredDateDDMMYY(int days) {
		Date d = new Date();
		SimpleDateFormat simple = new SimpleDateFormat("dd-MM-yyyy");
		simple.format(d);
		Calendar cal = simple.getCalendar();
		cal.add(Calendar.DAY_OF_MONTH, days);
		String reqDate = simple.format(cal.getTime());
		return reqDate;
	}

	public String getSystemDateAndTimeForSS() {
		Date d = new Date();
		String currDateAndTime = d.toString().replace(" ", "_").replace(":", "_");

		return currDateAndTime;
	}
}
