package BaiTap4;

import java.time.*;
import java.util.*;

public class Main {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		ZoneId viet = ZoneId.of("Asia/Ho_Chi_Minh");
		ZoneId japan = ZoneId.of("Asia/Tokyo");
		ZoneId america = ZoneId.of("America/New_York");
		System.out.println("Nhập số lượng log: ");
		int n = Integer.parseInt(sc.nextLine());
		LoginLog[] arr = new LoginLog[n];
		for (int i = 0; i < n; i++) {
			System.out.println("Nhập vào user thứ" + i + 1);
			String username = sc.nextLine();
			System.out.println("Nhập vào login");
			int year = sc.nextInt();
			int month = sc.nextInt();
			int day = sc.nextInt();
			int hour = sc.nextInt();
			int minute = sc.nextInt();
			ZonedDateTime login = ZonedDateTime.of(year, month, day, hour, minute, 0, 0, viet);
			System.out.println("Nhập vào logout");
			int year2 = sc.nextInt();
			int month2 = sc.nextInt();
			int day2 = sc.nextInt();
			int hour2 = sc.nextInt();
			int minute2 = sc.nextInt();
			ZonedDateTime logout = ZonedDateTime.of(year2, month2, day2, hour2, minute2, 0, 0, viet);
			arr[i] = new LoginLog(username, login, logout);
		}
		System.out.println("GIỜ BÊN NHẬT");
		for (int i = 0; i < n; i++) {
			System.out.println(arr[i].username);
			System.out.println("Login: " + arr[i].login.withZoneSameInstant(japan));
			System.out.println("Logout: " + arr[i].logout.withZoneSameInstant(japan));
			System.out.println();
		}
		System.out.println("GIỜ BÊN MỸ");
		for (int i = 0; i < n; i++) {
			System.out.println(arr[i].username);
			System.out.println("Login: " + arr[i].login.withZoneSameInstant(america));
			System.out.println("Logout: " + arr[i].login.withZoneSameInstant(america));
			System.out.println();
		}
		System.out.println(" ONLINE > 2 GIỜ ");
		for (int i = 0; i < n; i++) {

			if (arr[i].getOnlineHour() > 2) {
				System.out.println(arr[i].username + " online " + arr[i].getOnlineHour() + " giờ");
			}
		}
		System.out.println("Tính Tổng Tgian Online Từng User ");
		for (int i = 0; i < n; i++) {
			long total = 0;

			for (int j = 0; j < n; j++) {
				if (arr[j].username.equals(arr[i].username)) {
					total += arr[j].getOnlineMinute();
				}
			}

			System.out.println("Tổng của " + arr[i].username + "là " + ": " + total + " phút");
		}

	}

}
