package Bai2;

import java.time.*;

public class MovieBooking {
	String bookingId;
	String movieName;
	LocalDateTime showTime;
	LocalDateTime bookingTime;

	public MovieBooking(String id, String movie, LocalDateTime show, LocalDateTime book) {
		bookingId = id;
		movieName = movie;
		showTime = show;
		bookingTime = book;
	}

	public long minutesBeforeShow() {
		return Duration.between(bookingTime, showTime).toMinutes();
	}

	public String getStatus() {
		long m = minutesBeforeShow();
		if (m < 0)
			return "Không hợp lệ";
		if (m >= 60)
			return "Đặt sớm";
		return "Đặt trễ";
	}

}
