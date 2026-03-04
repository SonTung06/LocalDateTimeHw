package Bai1;

import java.time.*;
import java.util.*;

public class Main {
	public static void main(String[] args) {

		WorkShift[] arr = new WorkShift[2];

		arr[0] = new WorkShift("An", LocalDateTime.of(2026, 3, 1, 22, 0), LocalDateTime.of(2026, 3, 2, 6, 0));

		arr[1] = new WorkShift("Bình", LocalDateTime.of(2026, 3, 1, 8, 0), LocalDateTime.of(2026, 3, 1, 17, 0));

		for (int i = 0; i < arr.length - 1; i++) {
			for (int j = i + 1; j < arr.length; j++) {
				if (arr[i].startTime.isAfter(arr[j].startTime)) {
					WorkShift temp = arr[i];
					arr[i] = arr[j];
					arr[j] = temp;
				}
			}
		}

		WorkShift longest = arr[0];

		for (int i = 0; i < arr.length; i++) {
			Duration d = arr[i].getDuration();

			System.out.println(arr[i].employeeName);
			System.out.println("Giờ làm: " + d.toHours() + (d.toMinutes() % 60));
			System.out.println("Qua ngày hay chưa " + arr[i].isOvernight());
			System.out.println();

			if (d.compareTo(longest.getDuration()) > 0) {
				longest = arr[i];
			}
		}

		System.out.println("Ca dài nhất: " + longest.employeeName);
	}

}
