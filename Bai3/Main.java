package Bai3;

import java.time.*;

public class Main {
	public static void main(String[] args) {

		RentalContract[] arr = new RentalContract[2];

		arr[0] = new RentalContract("C01", "Tùng", LocalDate.of(2025, 1, 1), LocalDate.of(2026, 4, 1), 5000000);

		arr[1] = new RentalContract("C02", "An", LocalDate.of(2024, 1, 1), LocalDate.of(2025, 3, 20), 4000000);

		System.out.println(" DANH SÁCH HỢP ĐỒNG ");

		for (int i = 0; i < arr.length; i++) {

			Period p = arr[i].getDuration();

			System.out.println("Mã: " + arr[i].contractId);
			System.out.println("Người thuê: " + arr[i].tenantName);
			System.out.println(
					"Thời gian thuê: " + p.getYears() + " năm " + p.getMonths() + " tháng " + p.getDays() + " ngày");
			System.out.println("Tổng tiền: " + arr[i].totalCost());
			System.out.println("Trạng thái: " + arr[i].getStatus());
		}

		System.out.println(" HỢP ĐỒNG SẮP HẾT HẠN ");

		for (int i = 0; i < arr.length; i++) {

			if (arr[i].getStatus().equals("Sắp hết hạn")) {

				System.out.println(arr[i].contractId + " - " + arr[i].tenantName);
			}
		}
	}

}
