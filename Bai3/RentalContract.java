package Bai3;

import java.time.*;

public class RentalContract {

	String contractId;
	String tenantName;
	LocalDate startDate;
	LocalDate endDate;
	double pricePerMonth;

	public RentalContract(String contractId, String tenantName, LocalDate startDate, LocalDate endDate,
			double pricePerMonth) {

		this.contractId = contractId;
		this.tenantName = tenantName;
		this.startDate = startDate;
		this.endDate = endDate;
		this.pricePerMonth = pricePerMonth;
	}

	public Period getDuration() {

		Period period = Period.between(startDate, endDate);
		return period;

	}

	public double totalCost() {

		Period period = getDuration();

		int years = period.getYears();
		int months = period.getMonths();

		int totalMonths = years * 12 + months;

		double total = totalMonths * pricePerMonth;

		return total;

	}

	public String getStatus() {

		LocalDate now = LocalDate.now();

		if (now.isAfter(endDate)) {

			return "Đã hết hạn";

		} else {

			Period remaining = Period.between(now, endDate);

			if (remaining.getMonths() == 0 && remaining.getDays() <= 30) {

				return "Sắp hết hạn";

			} else {

				return "Còn hiệu lực";

			}
		}
	}
}
