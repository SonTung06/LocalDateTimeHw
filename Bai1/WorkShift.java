package Bai1;

import java.time.*;

public class WorkShift {
	String employeeName;
	LocalDateTime startTime;
	LocalDateTime endTime;

	public WorkShift(String name, LocalDateTime start, LocalDateTime end) {
		employeeName = name;
		startTime = start;
		endTime = end;
	}

	public Duration getDuration() {
		return Duration.between(startTime, endTime);
	}

	public boolean isOvernight() {
		return !startTime.toLocalDate().equals(endTime.toLocalDate());
	}

}
