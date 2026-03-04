package BaiTap4;

import java.time.*;

public class LoginLog {
	 String username;
	 ZonedDateTime login;
	 ZonedDateTime logout;

	public LoginLog(String username, ZonedDateTime login, ZonedDateTime logout) {
		if (logout.isBefore(login)) {
			throw new IllegalArgumentException("Logout phải sau Login");
		}
		this.username = username;
		this.login = login;
		this.logout = logout;
	}

	public long getOnlineMinute() {
		Duration dr = Duration.between(logout, login);
		return dr.toMinutes();

	}

	public long getOnlineHour() {
		Duration dr = Duration.between(logout, login);
		return dr.toHours();
	}

}
