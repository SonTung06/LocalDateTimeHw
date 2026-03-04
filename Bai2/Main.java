package Bai2;

import java.time.*;

public class Main {
	public static void main(String[] args) {

		MovieBooking[] arr = new MovieBooking[3];

		arr[0] = new MovieBooking("B01", "Avengers", LocalDateTime.of(2026, 3, 1, 20, 0),
				LocalDateTime.of(2026, 3, 1, 18, 0));

		arr[1] = new MovieBooking("B02", "Batman", LocalDateTime.of(2026, 3, 1, 20, 0),
				LocalDateTime.of(2026, 3, 1, 19, 30));

		arr[2] = new MovieBooking("B03", "Joker", LocalDateTime.of(2026, 3, 1, 20, 0),
				LocalDateTime.of(2026, 3, 1, 21, 0));

		for (int i = 0; i < arr.length - 1; i++) {
			for (int j = i + 1; j < arr.length; j++) {
				if (arr[i].showTime.isAfter(arr[j].showTime)) {
					MovieBooking temp = arr[i];
					arr[i] = arr[j];
					arr[j] = temp;
				}
			}
		}

		int invalid = 0;

		for (int i = 0; i < arr.length; i++) {
			System.out.println(arr[i].bookingId + "  " + arr[i].minutesBeforeShow() + "   " + arr[i].getStatus());

			if (arr[i].getStatus().equals("Không hợp lệ")) {
				invalid++;
			}
		}

		System.out.println("Vé không hợp lệ: " + invalid);
	}

}
