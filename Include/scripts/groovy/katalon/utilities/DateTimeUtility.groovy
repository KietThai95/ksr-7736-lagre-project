package katalon.utilities
import java.text.SimpleDateFormat
import java.time.LocalDate
import java.time.LocalDateTime

import org.joda.time.DateTime
import org.joda.time.format.DateTimeFormat
import org.joda.time.format.DateTimeFormatter

public class DateTimeUtility {

	public static String getCurrentDateTime(String format = "ddMMyyHHmmss") {
		Date date = new Date();
		SimpleDateFormat formatter = new SimpleDateFormat(format);
		return formatter.format(date);
	}

	public static String getDateTimeFromCurrent(int days = 0, String format = "ddMMyyHHmmss") {
		def currentDateTime = LocalDateTime.now()
		def dateFromCurrent = currentDateTime.plusDays(days)
		java.time.format.DateTimeFormatter dateTimeFormatter = java.time.format.DateTimeFormatter.ofPattern(format)
		return dateFromCurrent.format(dateTimeFormatter)
	}

	public static Number changeFormatDateToMilliseconds(String format = "yyyy-MM-dd'T'HH:mm:ss.SSS",String dateTimeString) {
		def dateFormat = new SimpleDateFormat(format)
		def dateTime = dateFormat.parse(dateTimeString)
		def timestamp = dateTime.time
		return timestamp
	}

	public static DateTime changeFormatToDateTime(String format = "yyyy-MM-dd'T'HH:mm:ss.SSS",String dateString) {
		DateTimeFormatter dateTimeFormatter = DateTimeFormat.forPattern(format)
		def dateTime = dateTimeFormatter.parseDateTime(dateString)
		return dateTime
	}

	public static String plusMinutes(int numberOfMinutes, String format = "MM/dd/yyyy HH:mm") {
		Calendar date = Calendar.getInstance()
		long timeInSecs = date.getTimeInMillis()
		Date afterAddingMins = new Date(timeInSecs + (numberOfMinutes * 60 * 1000))
		SimpleDateFormat formatter = new SimpleDateFormat(format);
		return formatter.format(afterAddingMins);
	}

	public static String plusDays(int numberOfDays, String format = "ddMMyyHHmmss", String timeZoneId = "UTC") {
		Date date = new Date().plus(numberOfDays)
		SimpleDateFormat formatter = new SimpleDateFormat(format)
		formatter.setTimeZone(TimeZone.getTimeZone(timeZoneId))
		return formatter.format(date)
	}

	public static String currentDay(String format = "MMMMM d, YYYY") {
		plusDays(0, format);
	}

	public static String next30Days(String format = "MMMM d, YYYY") {
		plusDays(30, format);
	}

	public static String nextNDays(int numberOfDays, String format = "MMMM d, YYYY") {
		plusDays(numberOfDays, format);
	}

	public static String nextYear(String format = "MMMM d, YYYY") {
		Date date = new Date()
		def CurrentYear = Calendar.getInstance().get(Calendar.YEAR)
		Calendar calendar = Calendar.getInstance()
		calendar.setTime(date)
		calendar.add(Calendar.YEAR, 1)

		SimpleDateFormat formatter = new SimpleDateFormat(format);
		return formatter.format(calendar.getTime());
	}

	public static long convertDateToMillis(String dateStr, String format = "yyyy-MM-dd") {
		SimpleDateFormat dateFormat = new SimpleDateFormat(format)
		Date date = dateFormat.parse(dateStr)
		return date.getTime()
	}
}
